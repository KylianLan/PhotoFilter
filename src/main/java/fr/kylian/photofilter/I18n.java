package fr.kylian.photofilter;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.prefs.Preferences;

public class I18n {

    private static final String BUNDLE_BASE_NAME = "fr.kylian.photofilter.messages";
    private static final Preferences PREFS = Preferences.userNodeForPackage(I18n.class);
    private static final String PREF_KEY_LANG = "app_locale";

    private static Locale currentLocale;
    private static ResourceBundle bundle;

    static {
        String savedLang = PREFS.get(PREF_KEY_LANG, null);
        String lang = (savedLang != null) ? savedLang : Locale.getDefault().getLanguage();
        applyLocale(lang.equalsIgnoreCase("fr") ? Locale.FRENCH : Locale.ENGLISH);
    }

    private I18n() {}

    private static void applyLocale(Locale locale) {
        currentLocale = locale;
        Locale.setDefault(locale);
        bundle = ResourceBundle.getBundle(BUNDLE_BASE_NAME, locale);
    }

    public static void setLocale(Locale locale) {
        applyLocale(locale);
        PREFS.put(PREF_KEY_LANG, locale.getLanguage());
    }

    public static Locale getLocale() {
        return currentLocale;
    }

    public static ResourceBundle getBundle() {
        return bundle;
    }

    public static String get(String key) {
        try {
            return bundle.getString(key);
        } catch (MissingResourceException e) {
            return '!' + key + '!';
        }
    }

    public static String get(String key, Object... args) {
        try {
            return MessageFormat.format(bundle.getString(key), args);
        } catch (MissingResourceException e) {
            return '!' + key + '!';
        }
    }

}
