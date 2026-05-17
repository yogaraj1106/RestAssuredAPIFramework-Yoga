package api.endpoints;

public class Routes {

    public static String BASE_URL = "https://simple-books-api.click";

    // Authentication
    public static String CREATE_TOKEN = BASE_URL + "/api-clients/";

    // Books
    public static String GET_ALL_BOOKS = BASE_URL + "/books";

    public static String GET_SINGLE_BOOK = BASE_URL + "/books/{bookId}";

    // Orders
    public static String CREATE_ORDER = BASE_URL + "/orders";

    public static String GET_ALL_ORDERS = BASE_URL + "/orders";

    public static String GET_SINGLE_ORDER = BASE_URL + "/orders/{orderId}";

    public static String UPDATE_ORDER = BASE_URL + "/orders/{orderId}";

    public static String DELETE_ORDER = BASE_URL + "/orders/{orderId}";
}