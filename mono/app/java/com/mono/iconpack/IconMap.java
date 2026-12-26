package com.mono.iconpack;

import android.content.Context;
import android.content.res.XmlResourceParser;

import org.xmlpull.v1.XmlPullParser;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

/** Reads appfilter.xml: which app gets which icon. */
final class IconMap {
    /** Used where the picture can't change each day, such as a home screen shortcut. */
    private static final String DATELESS_CALENDAR = "calendar";

    private final Map<String, String> icons = new HashMap<>();
    private final Map<String, String> calendars = new HashMap<>();

    static IconMap load(Context context) throws Exception {
        IconMap map = new IconMap();
        int today = Calendar.getInstance().get(Calendar.DAY_OF_MONTH);
        XmlResourceParser xml = context.getResources().getXml(R.xml.appfilter);
        try {
            for (int e = xml.next(); e != XmlPullParser.END_DOCUMENT; e = xml.next()) {
                if (e != XmlPullParser.START_TAG) continue;
                String component = xml.getAttributeValue(null, "component");
                if ("item".equals(xml.getName())) {
                    map.icons.put(component, xml.getAttributeValue(null, "drawable"));
                } else if ("calendar".equals(xml.getName())) {
                    map.calendars.put(component, xml.getAttributeValue(null, "prefix") + today);
                }
            }
        } finally {
            xml.close();
        }
        return map;
    }

    /** Drawable name for an app's launch screen, or null if there is no icon for it. */
    String find(String packageName, String activityName) {
        String key = key(packageName, activityName);
        String today = calendars.get(key);
        return today != null ? today : icons.get(key);
    }

    /** Like find, but calendars get the generic icon instead of today's date. */
    String findFixed(String packageName, String activityName) {
        String key = key(packageName, activityName);
        return calendars.containsKey(key) ? DATELESS_CALENDAR : icons.get(key);
    }

    private static String key(String packageName, String activityName) {
        return "ComponentInfo{" + packageName + "/" + activityName + "}";
    }
}
