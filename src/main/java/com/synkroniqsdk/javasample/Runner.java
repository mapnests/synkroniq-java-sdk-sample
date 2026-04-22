package com.synkroniqsdk.javasample;

import com.technonext.synkroniq.SynkroniqSDK;
import com.technonext.synkroniq.data.ApiError;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Runner {
    private static String API_KEY = "YOUR_API_KEY";
    private static String PLATFORM = "web";
    private static Long TIMEOUT_MS = 30000L;
    private static int TOTAL_API_CALL = 1;
    private static int WAITING_TIME = 3000;


    public static void main(String[] args) {

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testGetServiceCategoryList();
            wait(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testGetServiceCategoryById();
            wait(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testGetServiceCategorySearch();
            wait(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testGetTicketsList();
            wait(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testCreateTicket();
            wait(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testGetTicketsArticleList();
            wait(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testCreateTicketArticle();
            wait(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testGetTicketsStatesList();
            wait(WAITING_TIME);
        }
        System.out.println();

        for (int i = 0; i < TOTAL_API_CALL; i++) {
            testUpdateTicket();
            wait(WAITING_TIME);
        }
        System.out.println();
    }

    private static void wait(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * API Call 1: Get Service Category List
     */
    private static void testGetServiceCategoryList() {
        new Thread(() -> {

            try {
                long startTime = System.currentTimeMillis();

                JSONObject json = new JSONObject();
                json.put("parent_id", 1);
                json.put("mobile", "01559541111");

                // Initialize the SDK
                SynkroniqSDK sdk = SynkroniqSDK.getInstance(API_KEY, PLATFORM, TIMEOUT_MS);

                // API Call
                sdk.getServiceCategoryList(json, new SynkroniqSDK.ResponseCallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        long duration = System.currentTimeMillis() - startTime;
                        System.out.println("[" + duration + " ms]" + " Get Service Category List Response -> Success: ");
                        System.out.println(response);
                    }

                    @Override
                    public void onError(ApiError error) {
                        System.err.println("Get Service Category List Response -> Error: " + error.getMessage());
                    }
                });

            }catch (JSONException e){
                e.printStackTrace();
            }
        })
                .start();
    }

    /**
     * API Call 2: Get Service Category By id
     */
    private static void testGetServiceCategoryById() {
        new Thread(() -> {

            try {
                long startTime = System.currentTimeMillis();

                JSONObject json = new JSONObject();
                json.put("id", 3);
                json.put("mobile", "01559541111");

                // Initialize the SDK
                SynkroniqSDK sdk = SynkroniqSDK.getInstance(API_KEY, PLATFORM, TIMEOUT_MS);

                // API Call
                sdk.getServiceCategory("1", json, new SynkroniqSDK.ResponseCallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        long duration = System.currentTimeMillis() - startTime;
                        System.out.println("[" + duration + " ms]" + " Get Service Category By Id Response -> Success: ");
                        System.out.println(response);
                    }

                    @Override
                    public void onError(ApiError error) {
                        System.err.println("Get Service Category By Id Response -> Error: " + error.getMessage());
                    }
                });

            }catch (JSONException e){
                e.printStackTrace();
            }
        })
                .start();
    }


    /**
     * API Call 3: Get Service Category Search
     */
    private static void testGetServiceCategorySearch() {
        new Thread(() -> {

            try {
                long startTime = System.currentTimeMillis();

                JSONObject json = new JSONObject();

                json.put("mobile", "01559541111");
                json.put("leaf_parents", true);
                json.put("query", "p");

                // Initialize the SDK
                SynkroniqSDK sdk = SynkroniqSDK.getInstance(API_KEY, PLATFORM, TIMEOUT_MS);

                // API Call
                sdk.getServiceCategorySearch(json, new SynkroniqSDK.ResponseCallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        long duration = System.currentTimeMillis() - startTime;

                        System.out.println("[" + duration + " ms]" + " Get Service Category Search Response -> Success: ");
                        System.out.println(response);
                    }

                    @Override
                    public void onError(ApiError error) {
                        System.err.println("Get Service Category Search Response -> Error: " + error.getMessage());
                    }
                });

            }catch (JSONException e){
                e.printStackTrace();
            }
        })
                .start();
    }

    /**
     * API Call 4: Get Tickets List
     */
    private static void testGetTicketsList() {
        new Thread(() -> {

            try {
                long startTime = System.currentTimeMillis();

                JSONObject json = new JSONObject();
                json.put("mobile", "01559541111");

                json.put("from_date", "2024-01-01T00:00:00Z");
                json.put("to_date", "2025-12-15T23:59:59Z");

                // Initialize the SDK
                SynkroniqSDK sdk = SynkroniqSDK.getInstance(API_KEY, PLATFORM, TIMEOUT_MS);

                // API Call
                sdk.getTicketsList(json, new SynkroniqSDK.ResponseCallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        long duration = System.currentTimeMillis() - startTime;
                        System.out.println("[" + duration + " ms]" + " Get Tickets List Response -> Success: ");
                        System.out.println(response);
                    }

                    @Override
                    public void onError(ApiError error) {
                        System.err.println("Get Tickets List Response -> Error: " + error.getMessage());
                    }
                });

            }catch (JSONException e){
                e.printStackTrace();
            }
        })
                .start();
    }

    /**
     * API Call 5: Create Ticket
     */
    private static void testCreateTicket(){
        new Thread(() -> {

            try {
                long startTime = System.currentTimeMillis();

                JSONObject json = new JSONObject();
                json.put("mobile", "01559541111");
                json.put("body", "issue details");
                json.put("service_category_id", 1);

                json.put("title", "VPN Connectivity Issue - Urgent");

                JSONArray attachmentsArray = new JSONArray();
                JSONObject attachment = new JSONObject();
                attachment.put("filename", "error_log.txt");
                attachment.put("data", "U2FtcGxlIGJhc2U2NCBlbmNvZGVkIGNvbnRlbnQ=");
                attachment.put("mime-type", "text/plain");
                attachment.put("content_type", "text/plain");

                attachmentsArray.put(attachment);
                json.put("attachments", attachmentsArray);

                // Initialize the SDK
                SynkroniqSDK sdk = SynkroniqSDK.getInstance(API_KEY, PLATFORM, TIMEOUT_MS);

                // API Call
                sdk.createTicket(json, new SynkroniqSDK.ResponseCallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        long duration = System.currentTimeMillis() - startTime;
                        System.out.println("[" + duration + " ms]" + " Create Ticket Response -> Success: ");
                        System.out.println(response);
                    }

                    @Override
                    public void onError(ApiError error) {
                        System.err.println("Create Ticket Response -> Error: " + error.getMessage());
                    }
                });

            }catch (JSONException e){
                e.printStackTrace();
            }
        })
                .start();
    }

    /**
     * API Call 6: Get Tickets Article List
     */

    private static void testGetTicketsArticleList() {
        new Thread(() -> {

            try {
                long startTime = System.currentTimeMillis();

                JSONObject json = new JSONObject();
                json.put("mobile", "01559541111");

                json.put("ticket_id", 108);
                json.put("page", 1);
                json.put("limit", 5);

                // Initialize the SDK
                SynkroniqSDK sdk = SynkroniqSDK.getInstance(API_KEY, PLATFORM, TIMEOUT_MS);

                // API Call
                sdk.getTicketsArticleList(json, new SynkroniqSDK.ResponseCallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        long duration = System.currentTimeMillis() - startTime;
                        System.out.println("[" + duration + " ms]" + " Get Tickets Article List Response -> Success: ");
                        System.out.println(response);
                    }

                    @Override
                    public void onError(ApiError error) {
                        System.err.println("Get Tickets Article List Response -> Error: " + error.getMessage());
                    }
                });

            }catch (JSONException e){
                e.printStackTrace();
            }
        })
                .start();
    }

    /**
     * API Call 7: Create Ticket Article
     */
    private static void testCreateTicketArticle(){
        new Thread(() -> {

            try {
                long startTime = System.currentTimeMillis();

                JSONObject json = new JSONObject();
                json.put("mobile", "01559541111");
                json.put("ticket_id", 108);
                json.put("body", "sample body");

                JSONArray attachmentsArray = new JSONArray();
                JSONObject attachment = new JSONObject();
                attachment.put("filename", "maintenance_report.pdf");
                attachment.put("data", "JVBERi0xLjQKJ...(base64_data)...");
                attachment.put("mime-type", "application/pdf");
                attachment.put("content_type", "application/pdf");

                attachmentsArray.put(attachment);
                json.put("attachments", attachmentsArray);

                // Initialize the SDK
                SynkroniqSDK sdk = SynkroniqSDK.getInstance(API_KEY, PLATFORM, TIMEOUT_MS);

                // API Call
                sdk.createTicketArticle(json, new SynkroniqSDK.ResponseCallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        long duration = System.currentTimeMillis() - startTime;
                        System.out.println("[" + duration + " ms]" + " Create Ticket Article Response-> Success: ");
                        System.out.println(response);
                    }

                    @Override
                    public void onError(ApiError error) {
                        System.err.println("Create Ticket Article Response -> Error: " + error.getMessage());
                    }
                });

            }catch (JSONException e){
                e.printStackTrace();
            }
        })
                .start();
    }

    /**
     * API Call 8: Get Tickets States List
     */
    private static void testGetTicketsStatesList() {
        new Thread(() -> {

            try {
                long startTime = System.currentTimeMillis();

                JSONObject json = new JSONObject();
                json.put("mobile", "01559541111");

                // Initialize the SDK
                SynkroniqSDK sdk = SynkroniqSDK.getInstance(API_KEY, PLATFORM, TIMEOUT_MS);

                // API Call
                sdk.getTicketsStatesList(json, new SynkroniqSDK.ResponseCallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        long duration = System.currentTimeMillis() - startTime;
                        System.out.println("[" + duration + " ms]" + " Get Tickets States List Response -> Success: ");
                        System.out.println(response);
                    }

                    @Override
                    public void onError(ApiError error) {
                        System.err.println("Get Tickets States List Response -> Error: " + error.getMessage());
                    }
                });

            }catch (JSONException e){
                e.printStackTrace();
            }
        })
                .start();
    }

    /**
     * API Call 9: Ticket Update
     */
    private static void testUpdateTicket() {
        new Thread(() -> {

            try {
                long startTime = System.currentTimeMillis();

                JSONObject json = new JSONObject();
                json.put("mobile", "01559541111");
                json.put("title", "Updated VPN Connectivity Issue - Resolved");
                json.put("state_id", 3);
                json.put("priority_id", 2);
                json.put("group_id", 1);
                json.put("owner_id", 12);
                json.put("service_category_id", 1);
                json.put("note", "VPN configuration updated.");

                // Initialize the SDK
                SynkroniqSDK sdk = SynkroniqSDK.getInstance(API_KEY, PLATFORM, TIMEOUT_MS);

                // API Call
                sdk.updateTicket("108", json, new SynkroniqSDK.ResponseCallback<String>() {
                    @Override
                    public void onSuccess(String response) {
                        long duration = System.currentTimeMillis() - startTime;
                        System.out.println("[" + duration + " ms]" + " Ticket Update Response -> Success: ");
                        System.out.println(response);
                    }

                    @Override
                    public void onError(ApiError error) {
                        System.err.println("Ticket Update Response -> Error: " + error.getMessage());
                    }
                });

            } catch (JSONException e) {
                e.printStackTrace();
            }
        })
                .start();
    }
}