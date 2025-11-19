# mini-swif-device-compliance

A small learning project I built while learning **Scala 3**, **ZIO**, **zio-http**,
and **Caliban**.  
It implements a simple **device compliance** domain and exposes it via a
GraphQL API.

The project is **simple but working end-to-end**:

- Scala 3
- ZIO Core
- zio-http (HTTP server)
- Caliban + caliban-quick (GraphQL + GraphiQL)
- In-memory repositories:
    - `InMemoryDeviceRepo`
    - `InMemoryPolicyRepo`
- Domain model:
    - `Device`
    - `Policy`
    - `ComplianceResult`
- GraphQL:
    - Queries:
        - `devices`
        - `device(id: ...)`
        - `policies`
        - `complianceForDevice(deviceId: ...)`
    - Mutations:
        - `registerDevice`
        - `definePolicy`
        - `touchDevice`
        - `runCompliance`

This demo focuses on correctness and clarity rather than completeness or
production features.

---

## 🚀 How to run

1. Install **sbt**

2. Clone the repo:

```bash
git clone https://github.com/chetdoi2908/mini-swif-device-compliance
cd mini-swif-device-compliance
```

3. Run the server:

```bash
sbt run
```

The app starts a `zio-http` server on **port 8080** with:

- **GraphQL endpoint:**  
  `http://localhost:8080/api/graphql`

- **GraphiQL UI:**  
  `http://localhost:8080/graphiql`

(see `Main.scala` for routing details)

---

## 📡 Example GraphQL Queries

### ➤ List all devices
```graphql
query {
  devices {
    id
    name
    ownerEmail
    os
    osVersion
    lastSeenAt
    tags
  }
}
```

### ➤ Get device by id
```graphql
query {
  device(id: "dev-1") {
    id
    name
    os
    osVersion
  }
}
```

### ➤ List policies
```graphql
query {
  policies {
    id
    name
    targetOs
    minVersion
  }
}
```

### ➤ Check compliance for a device
```graphql
query {
  complianceForDevice(deviceId: "dev-1") {
    device {
      id
      name
    }
    policy {
      id
      name
    }
    status
    reason
  }
}
```

> Note: field names in the examples match the domain models in the repository.  
> If you extend the domain, update examples accordingly.

---

## 🛠 Technical Notes

This is a small learning/demo project built around:

### **Repositories**
- `InMemoryDeviceRepo`  
  Stores sample devices (`dev-1`, `dev-2`) and supports:
    - list
    - get
    - register
    - touch (update lastSeenAt)

- `InMemoryPolicyRepo`  
  Stores simple OS-based policies.

### **Compliance Logic**
`SimpleComplianceService` performs per-policy checks:

1. Load device
2. Filter policies matching the device OS
3. Compare `device.osVersion` and `policy.minVersion`
4. Produce `ComplianceResult` with:
    - `Pass` / `Fail`
    - human-readable reason string

Version comparison splits `"x.y.z"` into integer parts and compares them
component-by-component.

### **GraphQL Layer**
- Schema is defined by:
    - `Queries.fromServices(...)`
    - `Mutations.fromServices(...)`
- Served via:
    - `Api.makeApi(...)`
    - `zio-http` routes in `Main.scala`

---

## 📚 Why I built this

I built this project to:

- Practice **Scala 3** and **ZIO**
- Learn **Caliban** (GraphQL for ZIO)
- Understand how a small backend service can be structured in this stack
- Explore a domain similar to **device compliance / Shadow IT governance**
- Move from a Java/Spring background toward a more functional, ZIO-based style

I plan to improve it over time:

- Add tests (ZIO Test)
- Add more functional patterns
- Add MongoDB instead of in-memory repos
- Extend the GraphQL schema

---

## ✔ Status

This is a **learning project**, not meant to be production-ready, but it shows:

- ZIO effects
- Caliban GraphQL
- API wiring
- Service layering
- Simple functional logic
- A real domain  
