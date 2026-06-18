# Code API


> **API Documentation** | Generated on 2026-06-08 18:05:16

---

# Code API Documentation

---

## 1. Overview

* **API Name:** Code API
* **Purpose / Business Value:** The Code API provides endpoints to manage patient records and appointments, allowing users to create, retrieve, update, and delete patient information and appointment details.
* **Base URL:** `http://localhost:8080/api/v1`
* **API Version:** v1
* **Supported Formats:** JSON
* **Detected Frameworks:** Spring Boot
* **Total Endpoints:** 8
* **Last Updated:** 2026-06-08 18:05:16

### Key Features

* CRUD operations for patients
* CRUD operations for appointments
* Pagination support for patient and appointment listings
* Rate limiting to control API usage

### Endpoint Distribution

| Method | Count | Description |
|--------|-------|-------------|
| `GET` | 3 | Data retrieval, resource updates |
| `POST` | 2 | Submit data and execute operations |
| `PUT` | 1 | Resource updates |
| `PATCH` | 1 | Resource updates |
| `DELETE` | 1 | Resource removal |

---

## 2. Authentication & Authorization

* **Authentication Type:** Token
* **How to Obtain Credentials:** No authentication is required for accessing the API.
* **How to Pass Credentials:** Header

### Authentication Endpoints

* `GET /api/v1/patients` - Authentication
* `GET /api/v1/patients/{patientId}` - Authentication
* `POST /api/v1/patients` - Authentication
* `PUT /api/v1/patients/{patientId}` - Authentication
* `DELETE /api/v1/patients/{patientId}` - Authentication

**Example Header:**

```
Authorization: Token <token>
```

---

## 3. Common Headers

The following headers are commonly used across all endpoints:

| Header | Required | Description |
|:-------|:--------:|:------------|
| Content-Type | Yes | application/json |

---

## 4. Error Handling

| Status Code | Meaning |
|:-----------:|:--------|
| 200 | Success |
| 400 | Bad Request |
| 401 | Unauthorized |
| 404 | Not Found |
| 500 | Internal Server Error |

**Error Response Format:**

```json
{
  "status": 400,
  "message": "Error message",
  "data": null
}
```

### Common Error Types

| Error Code | Description |
|:----------:|:------------|
| `VALIDATION_ERROR` | Input validation failed |
| `NOT_FOUND` | Requested resource was not found |

---

## 5. Resource Endpoints

### Appointments

#### GET – Fetch Resource

*Retrieve operations using the GET method*

#### List Appointments

**Method:** GET
**Endpoint:** `/api/v1/appointments`

🔄 **Idempotent:** This operation is idempotent - multiple identical requests have the same effect as a single request.

**Description:** The GET /api/v1/appointments endpoint retrieves a list of appointments based on optional query parameters such as patientId, providerId, and date range (from and to).

**Request Headers:**

No required request headers.

**Query Parameters:**

| Name | Type | Required | Description |
|:-----|:----:|:--------:|:------------|
| `patientId` | string | No | Query parameter |
| `providerId` | string | No | Query parameter |
| `from` | string | No | Query parameter |
| `to` | string | No | Query parameter |

**Response**

**Status Code:** `200 Success`

```json
{
  "type": "object",
  "properties": {
    "count": {
      "type": "integer",
      "example": 4
    },
    "next": {
      "type": "string",
      "example": null
    },
    "previous": {
      "type": "string",
      "example": null
    },
    "results": {
      "type": "array",
      "items": {
        "type": "object",
        "properties": {}
      }
    }
  }
}
```

**Code Examples:**

**cURL:**
```bash
curl -X GET 'http://localhost:8080/api/v1/appointments?patientId=value&providerId=value&from=value&to=value'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/appointments?patientId=value&providerId=value&from=value&to=value'

response = requests.get(url)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/appointments?patientId=value&providerId=value&from=value&to=value';
const options = {
  method: 'GET',
};

fetch(url, options)
  .then(response => response.json())
  .then(data => console.log(data));
```

---

*Source: `SampleCarematixApiController.java`*

#### POST – Create Resource

*Create operations using the POST method*

#### Schedule Appointment

**Method:** POST
**Endpoint:** `/api/v1/appointments`

**Description:** The POST /api/v1/appointments endpoint is designed to schedule a new appointment for a patient with a healthcare provider.

**Validation:** Request body is not validated (no `@Valid` annotation).

**Request Headers:**

| Header | Required | Value |
|:-------|:--------:|:------|
| Content-Type | Yes | application/json |

**Request Body:**

```json
{
  "patientId": "abc123",
  "providerId": "abc123",
  "startsAt": "example_startsAt",
  "reason": "example_reason"
}
```

| Field | Type | Required | Description |
|:------|:----:|:--------:|:------------|
| `patientId` | string | Yes | Field value |
| `providerId` | string | Yes | Field value |
| `startsAt` | string | Yes | Field value |
| `reason` | string | Yes | Field value |

**Response**

**Status Code:** `201 Created`

```json
{
  "id": "abc123",
  "patientId": "abc123",
  "providerId": "abc123",
  "startsAt": "example_startsAt",
  "reason": "example_reason"
}
```

**Possible Status Codes:**

| Status Code | Scenario | Description |
|:------------|:---------|:------------|
| `201` | Resource created successfully | Source: Spring handler |


**Code Examples:**

**cURL:**
```bash
curl -X POST 'http://localhost:8080/api/v1/appointments' \
  -H 'Content-Type: application/json' \
  -d '{"patientId": "abc123", "providerId": "abc123", "startsAt": "example_startsAt", "reason": "example_reason"}'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/appointments'
data = {
  "patientId": "abc123",
  "providerId": "abc123",
  "startsAt": "example_startsAt",
  "reason": "example_reason"
}

response = requests.post(url, json=data)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/appointments';
const options = {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
  "patientId": "abc123",
  "providerId": "abc123",
  "startsAt": "example_startsAt",
  "reason": "example_reason"
})
};

fetch(url, options)
  .then(response => response.json())
  .then(data => console.log(data));
```

---

*Source: `SampleCarematixApiController.java`*

#### PATCH – Partial Update

*Update operations using the PATCH method*

#### Update Appointment Status

**Method:** PATCH
**Endpoint:** `/api/v1/appointments/{appointmentId}/status`

**Description:** The PATCH /api/v1/appointments/{appointmentId}/status endpoint is designed to update the status of a specific appointment identified by appointmentId.

**Validation:** Request body is not validated (no `@Valid` annotation).

**Request Headers:**

| Header | Required | Value |
|:-------|:--------:|:------|
| Content-Type | Yes | application/json |

**Path Parameters:**

| Parameter | Type | Required | Description |
|:----------|:----:|:--------:|:------------|
| `appointmentId` | string | Yes | Resource identifier |

**Request Body:**

```json
{
  "patientId": "abc123",
  "providerId": "abc123",
  "status": "active",
  "note": "example_note"
}
```

| Field | Type | Required | Description |
|:------|:----:|:--------:|:------------|
| `patientId` | string | Yes | Field value |
| `providerId` | string | Yes | Field value |
| `status` | string | Yes | Field value |
| `note` | string | Yes | Field value |

**Response**

**Status Code:** `200 Success`

```json
{
  "id": "abc123",
  "patientId": "abc123",
  "providerId": "abc123",
  "startsAt": "example_startsAt",
  "reason": "example_reason"
}
```

**Code Examples:**

**cURL:**
```bash
curl -X PATCH 'http://localhost:8080/api/v1/appointments/123/status' \
  -H 'Content-Type: application/json' \
  -d '{"patientId": "abc123", "providerId": "abc123", "status": "active", "note": "example_note"}'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/appointments/123/status'
data = {
  "patientId": "abc123",
  "providerId": "abc123",
  "status": "active",
  "note": "example_note"
}

response = requests.patch(url, json=data)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/appointments/123/status';
const options = {
  method: 'PATCH',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
  "patientId": "abc123",
  "providerId": "abc123",
  "status": "active",
  "note": "example_note"
})
};

fetch(url, options)
  .then(response => response.json())
  .then(data => console.log(data));
```

---

*Source: `SampleCarematixApiController.java`*

### Patients

#### GET – Fetch Resource

*Retrieve operations using the GET method*

#### List Patients

**Method:** GET
**Endpoint:** `/api/v1/patients`

🔄 **Idempotent:** This operation is idempotent - multiple identical requests have the same effect as a single request.

**Description:** The GET /api/v1/patients endpoint retrieves a paginated list of patients, allowing users to filter results based on optional parameters such as search terms and patient status.

**Request Headers:**

No required request headers.

**Query Parameters:**

| Name | Type | Required | Description |
|:-----|:----:|:--------:|:------------|
| `page` | integer | No | Query parameter (Default: `1`) |
| `limit` | integer | No | Query parameter (Default: `20`) |
| `search` | string | No | Query parameter |
| `status` | string | No | Query parameter |

**Response**

**Status Code:** `200 Success`

```json
{
  "type": "object",
  "properties": {
    "count": {
      "type": "integer",
      "example": 4
    },
    "next": {
      "type": "string",
      "example": null
    },
    "previous": {
      "type": "string",
      "example": null
    },
    "results": {
      "type": "array",
      "items": {
        "type": "object",
        "properties": {}
      }
    }
  }
}
```

**Pagination:**

Style: Page Number

Parameters:
- `page` (integer) - Default: 1 - Page number
- `size` (integer) - Default: 20 - Page size

Response Format:
```json
{
  "content": [],
  "page": {
    "number": 0,
    "size": 20
  },
  "totalElements": 0,
  "totalPages": 0
}
```

**Code Examples:**

**cURL:**
```bash
curl -X GET 'http://localhost:8080/api/v1/patients?page=1&limit=20&search=value&status=value'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/patients?page=1&limit=20&search=value&status=value'

response = requests.get(url)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/patients?page=1&limit=20&search=value&status=value';
const options = {
  method: 'GET',
};

fetch(url, options)
  .then(response => response.json())
  .then(data => console.log(data));
```

---

*Source: `SampleCarematixApiController.java`*


---

#### Get Patient

**Method:** GET
**Endpoint:** `/api/v1/patients/{patientId}`

🔄 **Idempotent:** This operation is idempotent - multiple identical requests have the same effect as a single request.

**Description:** The GET /api/v1/patients/{patientId} endpoint retrieves detailed information about a specific patient identified by the patientId.

**Request Headers:**

No required request headers.

**Path Parameters:**

| Parameter | Type | Required | Description |
|:----------|:----:|:--------:|:------------|
| `patientId` | string | Yes | Resource identifier |

**Response**

**Status Code:** `200 Success`

```json
{
  "id": "abc123",
  "fullName": "John Doe",
  "dateOfBirth": "2025-01-14T00:00:00Z",
  "deviceId": "abc123",
  "conditions": [
    "example1",
    "example2"
  ],
  "contact": {}
}
```

**Code Examples:**

**cURL:**
```bash
curl -X GET 'http://localhost:8080/api/v1/patients/value'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/patients/value'

response = requests.get(url)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/patients/value';
const options = {
  method: 'GET',
};

fetch(url, options)
  .then(response => response.json())
  .then(data => console.log(data));
```

---

*Source: `SampleCarematixApiController.java`*

#### POST – Create Resource

*Create operations using the POST method*

#### Create Patient

**Method:** POST
**Endpoint:** `/api/v1/patients`

**Description:** The POST /api/v1/patients endpoint is designed to create a new patient record in the system.

**Validation:** Request body is not validated (no `@Valid` annotation).

**Request Headers:**

| Header | Required | Value |
|:-------|:--------:|:------|
| Content-Type | Yes | application/json |

**Request Body:**

```json
{
  "fullName": "John Doe",
  "dateOfBirth": "2025-01-14T00:00:00Z",
  "deviceId": "abc123",
  "conditions": [
    "example1",
    "example2"
  ],
  "contact": {}
}
```

| Field | Type | Required | Description |
|:------|:----:|:--------:|:------------|
| `fullName` | string | Yes | Field value |
| `dateOfBirth` | string | Yes | Field value |
| `deviceId` | string | Yes | Field value |
| `conditions` | array | Yes | Field value |
| `contact` | object | Yes | Field value |

**Response**

**Status Code:** `201 Created`

```json
{
  "id": "abc123",
  "fullName": "John Doe",
  "dateOfBirth": "2025-01-14T00:00:00Z",
  "deviceId": "abc123",
  "conditions": [
    "example1",
    "example2"
  ],
  "contact": {}
}
```

**Possible Status Codes:**

| Status Code | Scenario | Description |
|:------------|:---------|:------------|
| `201` | Resource created successfully | Source: Spring handler |


**Code Examples:**

**cURL:**
```bash
curl -X POST 'http://localhost:8080/api/v1/patients' \
  -H 'Content-Type: application/json' \
  -d '{"fullName": "John Doe", "dateOfBirth": "2025-01-14T00:00:00Z", "deviceId": "abc123", "conditions": ["example1", "example2"], "contact": {}}'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/patients'
data = {
  "fullName": "John Doe",
  "dateOfBirth": "2025-01-14T00:00:00Z",
  "deviceId": "abc123",
  "conditions": [
    "example1",
    "example2"
  ],
  "contact": {}
}

response = requests.post(url, json=data)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/patients';
const options = {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
  "fullName": "John Doe",
  "dateOfBirth": "2025-01-14T00:00:00Z",
  "deviceId": "abc123",
  "conditions": [
    "example1",
    "example2"
  ],
  "contact": {}
})
};

fetch(url, options)
  .then(response => response.json())
  .then(data => console.log(data));
```

---

*Source: `SampleCarematixApiController.java`*

#### PUT – Replace Resource

*Replace operations using the PUT method*

#### Update Patient

**Method:** PUT
**Endpoint:** `/api/v1/patients/{patientId}`

🔄 **Idempotent:** This operation is idempotent - multiple identical requests have the same effect as a single request.

**Description:** This endpoint allows for the updating of patient details in the system, specifically identified by the unique patientId.

**Validation:** Request body is not validated (no `@Valid` annotation).

**Request Headers:**

| Header | Required | Value |
|:-------|:--------:|:------|
| Content-Type | Yes | application/json |

**Path Parameters:**

| Parameter | Type | Required | Description |
|:----------|:----:|:--------:|:------------|
| `patientId` | string | Yes | Resource identifier |

**Request Body:**

```json
{
  "fullName": "John Doe",
  "dateOfBirth": "2025-01-14T00:00:00Z",
  "status": "active",
  "deviceId": "abc123",
  "conditions": [
    "example1",
    "example2"
  ],
  "contact": {}
}
```

| Field | Type | Required | Description |
|:------|:----:|:--------:|:------------|
| `fullName` | string | Yes | Field value |
| `dateOfBirth` | string | Yes | Field value |
| `status` | string | Yes | Field value |
| `deviceId` | string | Yes | Field value |
| `conditions` | array | Yes | Field value |
| `contact` | object | Yes | Field value |

**Response**

**Status Code:** `200 Success`

```json
{
  "id": "abc123",
  "fullName": "John Doe",
  "dateOfBirth": "2025-01-14T00:00:00Z",
  "deviceId": "abc123",
  "conditions": [
    "example1",
    "example2"
  ],
  "contact": {}
}
```

**Code Examples:**

**cURL:**
```bash
curl -X PUT 'http://localhost:8080/api/v1/patients/123' \
  -H 'Content-Type: application/json' \
  -d '{"fullName": "John Doe", "dateOfBirth": "2025-01-14T00:00:00Z", "status": "active", "deviceId": "abc123", "conditions": ["example1", "example2"], "contact": {}}'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/patients/123'
data = {
  "fullName": "John Doe",
  "dateOfBirth": "2025-01-14T00:00:00Z",
  "status": "active",
  "deviceId": "abc123",
  "conditions": [
    "example1",
    "example2"
  ],
  "contact": {}
}

response = requests.put(url, json=data)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/patients/123';
const options = {
  method: 'PUT',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
  "fullName": "John Doe",
  "dateOfBirth": "2025-01-14T00:00:00Z",
  "status": "active",
  "deviceId": "abc123",
  "conditions": [
    "example1",
    "example2"
  ],
  "contact": {}
})
};

fetch(url, options)
  .then(response => response.json())
  .then(data => console.log(data));
```

---

*Source: `SampleCarematixApiController.java`*

#### DELETE – Remove Resource

*Delete operations using the DELETE method*

#### Archive Patient

**Method:** DELETE
**Endpoint:** `/api/v1/patients/{patientId}`

🔄 **Idempotent:** This operation is idempotent - multiple identical requests have the same effect as a single request.

**Description:** The DELETE /api/v1/patients/{patientId} endpoint is designed to archive a patient record identified by the specified patientId.

**Request Headers:**

No required request headers.

**Path Parameters:**

| Parameter | Type | Required | Description |
|:----------|:----:|:--------:|:------------|
| `patientId` | string | Yes | Resource identifier |

**Response**

**Status Code:** `204 No Content`

No response body.

**Possible Status Codes:**

| Status Code | Scenario | Description |
|:------------|:---------|:------------|
| `204` | Successful request with no content | Source: Spring handler |


*Source: `SampleCarematixApiController.java`*


---

## 6. Versioning Strategy

* **Strategy:** URL-based
* **Current Version:** v1

### Detected API Versions

* `v1` - 8 endpoints

---

## 7. Changelog

| Version | Date | Changes |
|---------|------|---------|
| 1.0.0 | 2026-06-08 | Initial release with Patients endpoints, Appointments endpoints |

---

## API Documentation Best Practices

* Use nouns instead of verbs in URLs
* Return correct HTTP status codes
* Keep response formats consistent
* Always include example requests and responses
* Clearly document validation rules and edge cases
