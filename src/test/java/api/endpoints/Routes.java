package api.endpoints;

import utilities.ReadConfig;

public class Routes {

    public static ReadConfig config = new ReadConfig();
    public static String base_url = config.getApiBaseUrl();

    // Product Module
    public static String productsList_url = base_url + "/productsList";
    public static String brandsList_url = base_url + "/brandsList";
    public static String searchProduct_url = base_url + "/searchProduct";

    // User Module
    public static String createAccount_url = base_url + "/createAccount";
    public static String deleteAccount_url = base_url + "/deleteAccount";
    public static String updateAccount_url = base_url + "/updateAccount";
    public static String getUserDetail_url = base_url + "/getUserDetailByEmail";

    // Login Module
    public static String verifyLogin_url = base_url + "/verifyLogin";

    // UI URLs
    public static String ui_url = config.getUiUrl();
    public static String ui_login_url = ui_url + "/login";
    public static String ui_products_url = ui_url + "/products";
    public static String ui_cart_url = ui_url + "/view_cart";
    
}