package api.endpoints;

import utilities.ReadConfig;

public class Routes {

    public static ReadConfig config = new ReadConfig();
    public static String base_url = config.getApiBaseUrl();

    // UI URLs
    public static String ui_url = config.getUiUrl();
    public static String ui_login_url = ui_url + "/login";
    public static String ui_products_url = ui_url + "/products";
    public static String ui_cart_url = ui_url + "/view_cart";

}