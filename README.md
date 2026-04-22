# SynkroniqSDK — Java Sample App

This repository contains JAVA SDK that demonstrates how to call the Synkroniq ticketing and service-category services using the bundled `synkroniq-sdk-java-1.0.0.jar`. All network calls run on a background thread; results are dispatched to the main thread via completion callbacks.

#### The sample entry point is `com.synkroniqsdk.javasample.Runner`.

---

### Release Notes
#### v1.0.0
- Initial beta release
- Service Categories: list, get by ID, search
- Tickets: list, create, update
- Ticket Articles: list, add
- Ticket States: list

---

## Requirements

| Requirement | Minimum |
|---|---------|
| Java | 17      |

---

## Installation

SynkroniqSDK is shipped as a pre-built JAR.

### Step 1 — Add the JAR

Place the `synkroniq-sdk-java-1.0.0.jar` file into your project's `libs` directory:

```
your-project/
  libs/
    synkroniq-sdk-java-1.0.0.jar
```

### Step 2 — Declare the dependency

Add the following dependencies to your `build.gradle` file:

```gradle
// Required dependencies
dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
    implementation("org.json:json")
}
```

### Step 3 — Sync and import

Sync your project with Gradle, then import the SDK wherever needed:

```java
import com.technonext.synkroniq.SynkroniqSDK;
import com.technonext.synkroniq.data.ApiError;
```

---

## Getting Started

### **For API key, please contact with the Synkroniq Developer Team.**

Initialize the SDK once before making any API calls — typically in your `Runner.java` class:

```java
SynkroniqSDK sdk = SynkroniqSDK.getInstance(
    apiKey    = "YOUR_API_KEY", // API key will be provided upon request
    platform  = "android", // Platform identifier, such as "android", "iOS", "web" 
    timeoutMs = 30000L // optional, default 30,000 ms
);
```
### Parameters

| Parameter | Type | Required | Description |
|---|---|---|---|
| `apiKey` | `String` | Yes | API key issued by Synkroniq |
| `platform` | `String` | Yes | Client platform identifier, such as `web` or `android` |
| `timeoutMs` | `Long` | No | Request timeout in milliseconds |


`SynkroniqSDK.getInstance()` returns a singleton — calling it multiple times with the same key is safe.

---

## Common Request Body Fields

All API methods require the following user context fields in the JSON request body:

| Field | Type | Required | Description |
|---|---|---|---|
| `mobile` | `String` | Yes | User mobile number |

---

## API Coverage

The sample demonstrates all SDK calls exposed by `Runner.java`:

| # | Method | Purpose |
|---|---|---|
| 1 | `getServiceCategoryList` | Fetch all service categories |
| 2 | `getServiceCategory` | Fetch one service category by ID |
| 3 | `getServiceCategorySearch` | Search service categories |
| 4 | `getTicketsList` | Fetch tickets |
| 5 | `createTicket` | Create a new ticket |
| 6 | `getTicketsArticleList` | Fetch articles for a ticket |
| 7 | `createTicketArticle` | Add an article to a ticket |
| 8 | `getTicketsStatesList` | Fetch ticket states |
| 9 | `updateTicket` | Update an existing ticket |

---

### Service Categories

#### `getServiceCategoryList(jsonBody, callback)`

Fetches the full list of service categories.

**Endpoint:** `GET /api/sdk/v1/service_categories/`

**Signature:**
```java
public void getServiceCategoryList(
        JSONObject jsonBody,
        ResponseCallback<String> callback
)
```

**Request Body Fields:**

| Field | Type     | Required | Description        |
|---|----------|---|--------------------|
| `parent_id` | `Int`    | Yes | Parent ID          |
| `mobile` | `String` | Yes | User mobile number |


**Example:**
```java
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
```

---

#### `getServiceCategoryById(id, jsonBody, callback)`

Fetches a single service category by its ID.

**Endpoint:** `GET /api/sdk/v1/service_categories/{id}`

**Signature:**
```java
public void getServiceCategory(
        String id,
        JSONObject jsonBody,
        ResponseCallback<String> callback
)
```


**Request Body Fields:**

| Field | Type     | Required | Description        |
|---|----------|---|--------------------|
| `id` | Int      | Yes | ID                 |
| `mobile` | `String` | Yes | User mobile number |



**Example:**
```java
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
```

---

#### `getServiceCategorySearch(jsonBody, callback)`

Full-text search across service categories.

**Endpoint:** `GET /api/sdk/v1/service_categories/search`

**Signature:**
```java
public void getServiceCategorySearch(
    JSONObject jsonBody,
    ResponseCallback<String> callback
)
```

**Request Body Fields:**

| Field | Type     | Required | Description        |
|---|----------|---|--------------------|
| `mobile` | `String` | Yes | User mobile number |
| `leaf_parents` | `Boolen`   | Yes | Whether to return only leaf-parent categories  |
| `query` | `String` | Yes | Search Query String |



**Example:**
```java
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
```

---

### Tickets

#### `getTicketsList(jsonBody, callback)`

Retrieves the list of tickets.

**Endpoint:** `GET /api/sdk/v1/tickets/`

**Signature:**
```java
public void getTicketsList(
    JSONObject jsonBody,
    ResponseCallback<String> callback
)
```

**Request Body Fields:**

| Field | Type     | Required | Description        |
|---|----------|----------|--------------------|
| `mobile` | `String` | Yes      | User mobile number |
| `from_date` | `Date`   | Optional | Start Date         |
| `to_date` | `Date`   | Optional | End Date           |
| `customer_id` | `Int`    | Optional | Customer ID        |
| `state_id` | `Int` | Optional | State ID           |
| `group_id` | `Int` | Optional      | Group ID           |
| `owner_id` | `Int` | Optional      | Owner ID           |
| `priority_id` | `Int` | Optional      | Priority ID        |
| `service_category_id` | `Int` | Optional      | Service Category ID  |

### Note: getTicketsList support custom field type

**Example:**
```java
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
```

---

#### `createTicket(jsonBody, callback)`

Creates a new ticket.

**Endpoint:** `POST /api/sdk/v1/tickets/`

**Signature:**
```java
public void createTicket(
        JSONObject jsonBody,
        ResponseCallback<String> callback
)
```
**Request Body Fields**

| Field | Type | Required | Description |
|---|---|----------|---|
| `mobile` | `String` | Yes      | User mobile number |
| `body` | `String` | Yes      | Ticket description |
| `service_category_id` | `Int` | Yes      | Associated service category ID |
| `title` | `String` | Optional | Ticket title |
| `attachments` | `JSONArray` | Optional | List of attachment objects; can be empty |

**Attachment Object Fields**

Each item in `attachments` uses the following structure:

| Field | Type  | Description |
|---|---|---------------|
| `filename` | `String` | Attachment file name |
| `data` | `String` | Base64-encoded file content |
| `mime-type` | `String` | MIME type using the exact key from the sample |
| `content_type` | `String` | Content type using the exact key from the sample |


### Note: createTicket support custom field type

**Example:**
```java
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
```

---

### Ticket Articles

#### `getTicketsArticleList(jsonBody, callback)`

Retrieves articles associated with a ticket.

**Endpoint:** `GET /api/sdk/v1/ticket_articles`

**Signature:**
```java
public void getTicketsArticleList(
        JSONObject jsonBody,
        ResponseCallback<String> callback
)
```

**Request Body Fields:**

| Field | Type | Required | Description |
|---|---|----------|---|
| `mobile` | `String` | Yes | User mobile number |
| `ticket_id` | `Int` | Optional | ID of the ticket to fetch articles for |
| `page` | `Int` | Optional      | Page number for pagination |
| `limit` | `Int` | Optional      | Number of results per page |

**Example:**
```java
private static void testGetTicketsArticleList() {
    new Thread(() -> {

        try {
            long startTime = System.currentTimeMillis();

            JSONObject json = new JSONObject();
            json.put("mobile", "01559541111");

            json.put("ticket_id", 108);
            json.put("page", 1);
            json.put("limit", 50);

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
```

---

#### `createTicketArticle(jsonBody, callback)`

Adds an article (comment / note) to a ticket.

**Endpoint:** `POST /api/sdk/v1/ticket_articles/`

**Signature:**
```java
public void createTicketArticle(
        JSONObject jsonBody,
        ResponseCallback<String> callback
)
```

**Request Body Fields:**

| Field | Type | Required | Description |
|---|---|----------|---|
| `mobile` | `String` | Yes | User mobile number |
| `ticket_id` | `Int` | Yes      | ID of the ticket to add the article to |
| `body` | `String` | Yes      | Content of the article / comment |
| `attachments` | `JSONArray` | Optional | List of file attachments (can be empty) |

**Example:**
```java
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
```

---

### Ticket States

#### `getTicketsStatesList(jsonBody, callback)`

Retrieves all available ticket states.

**Endpoint:** `GET /api/sdk/v1/ticket_states/`

**Signature:**
```java
public void getTicketsStatesList(
        JSONObject jsonBody,
        ResponseCallback<String> callback
)
```
**Request Body Fields:**

| Field | Type | Required | Description |
|---|---|----------|---|
| `mobile` | `String` | Yes | User mobile number |


**Example:**
```java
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
```
---


### `updateTicket(id, jsonBody, callback)`

Updates an existing ticket.

**Endpoint:** `PATCH /api/sdk/v1/tickets/{id}`

**Signature:**
```java
public void updateTicket(
        String id,
        JSONObject jsonBody,
        ResponseCallback<String> callback
)
```

**Path Parameters**

| Field | Type | Required | Description |
|---|---|---|---|
| `id` | `String` | Yes | Ticket ID in the URL path |

**Request Body Fields**

| Field | Type | Required | Description |
|---|---|----------|---|
| `mobile` | `String` | Yes      | User mobile number |
| `title` | `String` | Optional      | Updated ticket title |
| `state_id` | `Int` | Optional      | New ticket state ID |
| `priority_id` | `Int` | Optional      | New ticket priority ID |
| `group_id` | `Int` | Optional      | Group ID assigned to the ticket |
| `owner_id` | `Int` | Optional      | Owner ID assigned to the ticket |
| `service_category_id` | `Int` | Optional      | Service category ID |
| `note` | `String` | Optional | Update note or internal note |

### Note: updateTicket support custom field type

**Example:**
```java
    private static void testUpdateTicket() {
    new Thread(() -> {

        try {
            long startTime = System.currentTimeMillis();

            JSONObject json = new JSONObject();
            json.put("mobile", "01559541111");
            json.put("title", "Updated VPN Connectivity Issue - Resolved");
            json.put("state_id", 3);
            json.put("priority_id", 2);
            json.put("group_id", 5);
            json.put("owner_id", 12);
            json.put("service_category_id", 102);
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
```

---

## Threading Model

- All SDK calls **must be made from a background thread** — never from the main (UI) thread.
- Callbacks are delivered on the **same background thread** the call was made from.
- To update the UI inside a callback, dispatch back to the main thread:


---
## Sample App Structure

The project sample is centered around `Runner.java`:

```text
com.synkroniqsdk.javasample/
└── Runner.java
```

`Runner.java` demonstrates the following calls:

- `getServiceCategoryList`
- `getServiceCategory`
- `getServiceCategorySearch`
- `getTicketsList`
- `createTicket`
- `getTicketsArticleList`
- `createTicketArticle`
- `getTicketsStatesList`
- `updateTicket`

---
## Quick Build Check

From the project root you can compile the sample with:

```bash
./gradlew build
```

If you want to run the `Runner` class from your IDE, set `com.synkroniqsdk.javasample.Runner` as the main class.

---

> **Troubleshooting:** If imports are unresolved after syncing, go to **File → Invalidate Caches → Invalidate and Restart**, then sync again.
