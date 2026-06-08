# Code API


> **API Documentation** | Generated on 2026-06-08 14:51:55

---

# Code API Documentation

---

## 1. Overview

* **API Name:** Code API
* **Purpose / Business Value:** The Code API provides endpoints for managing patients and appointments, allowing users to create, retrieve, update, and delete patient records and appointment details.
* **Base URL:** `http://localhost:8080/api/v1`
* **API Version:** v1
* **Supported Formats:** JSON
* **Detected Frameworks:** Spring Boot
* **Total Endpoints:** 8
* **Last Updated:** 2026-06-08 14:51:55

### Key Features

* CRUD operations for patients
* CRUD operations for appointments
* Pagination support for patient and appointment listings
* Rate limiting to control API usage

### Endpoint Distribution

| Method | Count | Description |
|--------|-------|-------------|
| `GET` | 3 | Data retrieval |
| `POST` | 2 | Submit data and execute operations |
| `PUT` | 1 | Resource updates |
| `PATCH` | 1 | Resource updates |
| `DELETE` | 1 | Resource removal |

---

## 2. Authentication & Authorization

* **Authentication Type:** Token
* **How to Obtain Credentials:** No authentication is required to access the API.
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
| Authorization | Optional | Auth token (not required for this API) |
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
| `NOT_FOUND` | Requested resource not found |

---

## 5. Resource Endpoints

### Appointments

#### GET – Fetch Resource

*Retrieve operations using the GET method*

#### List Appointments

**Method:** GET
**Endpoint:** `/api/v1/appointments`

🔄 **Idempotent:** This operation is idempotent - multiple identical requests have the same effect as a single request.

**Description:** The GET /api/v1/appointments endpoint retrieves a list of appointments based on optional query parameters such as patientId and providerId.

**Request Headers:**

| Header | Required | Value |
|:-------|:--------:|:------|
| Authorization | Yes | Token |

**Response**

**Status Code:** `200 OK`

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
curl -X GET 'http://localhost:8080/api/v1/api/v1/appointments' \
  -H 'Authorization: Token <token> YOUR_TOKEN'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/api/v1/appointments'
headers = {
    'Authorization': 'Token <token> YOUR_TOKEN',
}

response = requests.get(url, headers=headers)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/api/v1/appointments';
const options = {
  method: 'GET',
  headers: {
    'Authorization': 'Token <token> YOUR_TOKEN',
  }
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

**Description:** This endpoint allows clients to schedule an appointment by providing necessary details such as patient ID, provider ID, appointment start time, and reason for the appointment.

**Validation:** Request body is not validated (no `@Valid` annotation).

**Request Headers:**

| Header | Required | Value |
|:-------|:--------:|:------|
| Authorization | Yes | Token |
| Content-Type | Yes | application/json |

**Request Body:**

```json
{
  "type": "object",
  "properties": {
    "patientId": "generic-patient-id",
    "providerId": "generic-provider-id",
    "startsAt": "2023-10-01T10:00:00Z",
    "reason": "Routine check-up"
  },
  "required": "true",
  "has_wrapper": "false",
  "http_status_code": "201"
}
```

| Field | Type | Required | Description |
|:------|:----:|:--------:|:------------|
| `type` | object | No | Field value |
| `properties` | string | No | Field value |
| `required` | string | No | Field value |
| `has_wrapper` | string | No | Field value |
| `http_status_code` | string | No | Field value |

**Response**

**Status Code:** `200 OK`

```json
{
  "type": "object",
  "properties": {
    "appointmentId": "generic-appointment-id",
    "patientId": "generic-patient-id",
    "providerId": "generic-provider-id",
    "startsAt": "2023-10-01T10:00:00Z",
    "status": "scheduled",
    "reason": "Routine check-up"
  }
}
```

**Possible Status Codes:**

| Status Code | Scenario | Description |
|:------------|:---------|:------------|
| `200` | Successful request | Successful request |
| `201` | Resource created successfully | Source: HttpStatus |


**Response Examples by Status Code:**

**200 OK:**
```json
{
  "type": "object",
  "properties": {
    "appointmentId": "generic-appointment-id",
    "patientId": "generic-patient-id",
    "providerId": "generic-provider-id",
    "startsAt": "2023-10-01T10:00:00Z",
    "status": "scheduled",
    "reason": "Routine check-up"
  }
}
```


**⚠️ Validation Warnings:**

- `type`: Type mismatch: expected object, got string

**Code Examples:**

**cURL:**
```bash
curl -X POST 'http://localhost:8080/api/v1/api/v1/appointments' \
  -H 'Authorization: Token <token> YOUR_TOKEN' \
  -H 'Content-Type: application/json' \
  -d '{"type": "object", "properties": {"patientId": "generic-patient-id", "providerId": "generic-provider-id", "startsAt": "2023-10-01T10:00:00Z", "reason": "Routine check-up"}, "required": "true", "has_wrapper": "false", "http_status_code": "201"}'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/api/v1/appointments'
headers = {
    'Authorization': 'Token <token> YOUR_TOKEN',
}
data = {
  "type": "object",
  "properties": {
    "patientId": "generic-patient-id",
    "providerId": "generic-provider-id",
    "startsAt": "2023-10-01T10:00:00Z",
    "reason": "Routine check-up"
  },
  "required": "true",
  "has_wrapper": "false",
  "http_status_code": "201"
}

response = requests.post(url, headers=headers, json=data)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/api/v1/appointments';
const options = {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
    'Authorization': 'Token <token> YOUR_TOKEN',
  },
  body: JSON.stringify({
  "type": "object",
  "properties": {
    "patientId": "generic-patient-id",
    "providerId": "generic-provider-id",
    "startsAt": "2023-10-01T10:00:00Z",
    "reason": "Routine check-up"
  },
  "required": "true",
  "has_wrapper": "false",
  "http_status_code": "201"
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
| Authorization | Yes | Token |
| Content-Type | Yes | application/json |

**Path Parameters:**

| Parameter | Type | Required | Description |
|:----------|:----:|:--------:|:------------|
| `appointmentId` | string | Yes | Resource identifier |

**Request Body:**

```json
{
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties",
  "required": "sample_required",
  "has_wrapper": "sample_has_wrapper",
  "http_status_code": "sample_http_status_code"
}
```

| Field | Type | Required | Description |
|:------|:----:|:--------:|:------------|
| `type` | object | No | Field value |
| `properties` | string | No | Field value |
| `required` | string | No | Field value |
| `has_wrapper` | string | No | Field value |
| `http_status_code` | string | No | Field value |

**Response**

**Status Code:** `200 OK`

```json
{
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties"
}
```

**Code Examples:**

**cURL:**
```bash
curl -X PATCH 'http://localhost:8080/api/v1/api/v1/appointments/{appointmentId}/status' \
  -H 'Authorization: Token <token> YOUR_TOKEN' \
  -H 'Content-Type: application/json' \
  -d '{"type": {"id": 1, "name": "Sample type"}, "properties": "sample_properties", "required": "sample_required", "has_wrapper": "sample_has_wrapper", "http_status_code": "sample_http_status_code"}'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/api/v1/appointments/{appointmentId}/status'
headers = {
    'Authorization': 'Token <token> YOUR_TOKEN',
}
data = {
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties",
  "required": "sample_required",
  "has_wrapper": "sample_has_wrapper",
  "http_status_code": "sample_http_status_code"
}

response = requests.patch(url, headers=headers, json=data)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/api/v1/appointments/{appointmentId}/status';
const options = {
  method: 'PATCH',
  headers: {
    'Content-Type': 'application/json',
    'Authorization': 'Token <token> YOUR_TOKEN',
  },
  body: JSON.stringify({
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties",
  "required": "sample_required",
  "has_wrapper": "sample_has_wrapper",
  "http_status_code": "sample_http_status_code"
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

**Description:** The GET /api/v1/patients endpoint is designed to retrieve a paginated list of patients, allowing for optional filtering based on search criteria and status.

**Request Headers:**

| Header | Required | Value |
|:-------|:--------:|:------|
| Authorization | Yes | Token |

**Response**

**Status Code:** `200 OK`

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
curl -X GET 'http://localhost:8080/api/v1/api/v1/patients' \
  -H 'Authorization: Token <token> YOUR_TOKEN'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/api/v1/patients'
headers = {
    'Authorization': 'Token <token> YOUR_TOKEN',
}

response = requests.get(url, headers=headers)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/api/v1/patients';
const options = {
  method: 'GET',
  headers: {
    'Authorization': 'Token <token> YOUR_TOKEN',
  }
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

**Description:** The GET /api/v1/patients/{patientId} endpoint retrieves detailed information about a specific patient identified by their unique patient ID.

**Request Headers:**

| Header | Required | Value |
|:-------|:--------:|:------|
| Authorization | Yes | Token |

**Path Parameters:**

| Parameter | Type | Required | Description |
|:----------|:----:|:--------:|:------------|
| `patientId` | string | Yes | Resource identifier |

**Response**

**Status Code:** `200 OK`

```json
{
  "patientId": "UUID",
  "name": "Ava Sharma",
  "dateOfBirth": "1988-06-18",
  "status": "active",
  "recordNumber": "RPM-2201",
  "conditions": [
    "hypertension",
    "diabetes"
  ],
  "contactInfo": {
    "phone": "+15551234567",
    "email": "ava@example.com"
  }
}
```

**Code Examples:**

**cURL:**
```bash
curl -X GET 'http://localhost:8080/api/v1/api/v1/patients/{patientId}' \
  -H 'Authorization: Token <token> YOUR_TOKEN'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/api/v1/patients/{patientId}'
headers = {
    'Authorization': 'Token <token> YOUR_TOKEN',
}

response = requests.get(url, headers=headers)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/api/v1/patients/{patientId}';
const options = {
  method: 'GET',
  headers: {
    'Authorization': 'Token <token> YOUR_TOKEN',
  }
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
| Authorization | Yes | Token |
| Content-Type | Yes | application/json |

**Request Body:**

```json
{
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties",
  "required": "sample_required"
}
```

| Field | Type | Required | Description |
|:------|:----:|:--------:|:------------|
| `type` | object | No | Field value |
| `properties` | string | No | Field value |
| `required` | string | No | Field value |

**Response**

**Status Code:** `200 OK`

```json
{
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties"
}
```

**Code Examples:**

**cURL:**
```bash
curl -X POST 'http://localhost:8080/api/v1/api/v1/patients' \
  -H 'Authorization: Token <token> YOUR_TOKEN' \
  -H 'Content-Type: application/json' \
  -d '{"type": {"id": 1, "name": "Sample type"}, "properties": "sample_properties", "required": "sample_required"}'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/api/v1/patients'
headers = {
    'Authorization': 'Token <token> YOUR_TOKEN',
}
data = {
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties",
  "required": "sample_required"
}

response = requests.post(url, headers=headers, json=data)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/api/v1/patients';
const options = {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
    'Authorization': 'Token <token> YOUR_TOKEN',
  },
  body: JSON.stringify({
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties",
  "required": "sample_required"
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

**Description:** The PUT /api/v1/patients/{patientId} endpoint is designed to update the details of a specific patient identified by the patientId.

**Validation:** Request body is not validated (no `@Valid` annotation).

**Request Headers:**

| Header | Required | Value |
|:-------|:--------:|:------|
| Authorization | Yes | Token |
| Content-Type | Yes | application/json |

**Path Parameters:**

| Parameter | Type | Required | Description |
|:----------|:----:|:--------:|:------------|
| `patientId` | string | Yes | Resource identifier |

**Request Body:**

```json
{
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties",
  "required": "sample_required"
}
```

| Field | Type | Required | Description |
|:------|:----:|:--------:|:------------|
| `type` | object | No | Field value |
| `properties` | string | No | Field value |
| `required` | string | No | Field value |

**Response**

**Status Code:** `200 OK`

```json
{
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties"
}
```

**Code Examples:**

**cURL:**
```bash
curl -X PUT 'http://localhost:8080/api/v1/api/v1/patients/{patientId}' \
  -H 'Authorization: Token <token> YOUR_TOKEN' \
  -H 'Content-Type: application/json' \
  -d '{"type": {"id": 1, "name": "Sample type"}, "properties": "sample_properties", "required": "sample_required"}'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/api/v1/patients/{patientId}'
headers = {
    'Authorization': 'Token <token> YOUR_TOKEN',
}
data = {
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties",
  "required": "sample_required"
}

response = requests.put(url, headers=headers, json=data)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/api/v1/patients/{patientId}';
const options = {
  method: 'PUT',
  headers: {
    'Content-Type': 'application/json',
    'Authorization': 'Token <token> YOUR_TOKEN',
  },
  body: JSON.stringify({
  "type": {
    "id": 1,
    "name": "Sample type"
  },
  "properties": "sample_properties",
  "required": "sample_required"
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

🔔 **Webhook:** This endpoint receives webhook callbacks.

**Description:** The DELETE /api/v1/patients/{patientId} endpoint is designed to archive a patient record identified by the specified patientId.

**Request Headers:**

| Header | Required | Value |
|:-------|:--------:|:------|
| Authorization | Yes | Token |

**Path Parameters:**

| Parameter | Type | Required | Description |
|:----------|:----:|:--------:|:------------|
| `patientId` | string | Yes | Resource identifier |

**Response**

**Status Code:** `200 OK`

```json
{
  "message": "Deleted successfully"
}
```

**Code Examples:**

**cURL:**
```bash
curl -X DELETE 'http://localhost:8080/api/v1/api/v1/patients/{patientId}' \
  -H 'Authorization: Token <token> YOUR_TOKEN'
```

**Python (requests):**
```python
import requests

url = 'http://localhost:8080/api/v1/api/v1/patients/{patientId}'
headers = {
    'Authorization': 'Token <token> YOUR_TOKEN',
}

response = requests.delete(url, headers=headers)
print(response.json())
```

**JavaScript (fetch):**
```javascript
const url = 'http://localhost:8080/api/v1/api/v1/patients/{patientId}';
const options = {
  method: 'DELETE',
  headers: {
    'Authorization': 'Token <token> YOUR_TOKEN',
  }
};

fetch(url, options)
  .then(response => response.json())
  .then(data => console.log(data));
```

---

*Source: `SampleCarematixApiController.java`*


---

## 6. Rate Limiting

**Rate Limiting:** Enabled

* **User:** 100/minute

### Rate Limit Headers

| Header | Description |
|--------|-------------|
| `X-RateLimit-Limit` | Total allowed requests per minute |
| `X-RateLimit-Remaining` | Requests remaining in the current window |
| `X-RateLimit-Reset` | Time when the rate limit will reset |

### Retry Strategy

When rate limited (429 status), wait for the time specified in `Retry-After` header.

---

## 7. Versioning Strategy

* **Strategy:** URL-based
* **Current Version:** v1

### Detected API Versions

* `v1` - 8 endpoints

---

## 8. Changelog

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
