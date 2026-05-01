# 2. OTT Streaming Platform

## 1. Scenario
A video streaming platform offering HD/4K streaming, recommendations, multi-device access, and subscription services.

---

## 2. Constraints
- High bandwidth requirement  
- Global scalability  
- Zero buffering expectation  
- Large storage requirement  

---

## 3. Cloud Deployment & Service Model

### Deployment Model:
**Public Cloud (AWS / Azure / GCP)**  
- Global availability  
- High scalability  

### Service Model:
- **IaaS:** Servers, storage, networking  
- **PaaS:** Backend services and APIs  

---

## 4. Video Delivery System Design

### CDN (Content Delivery Network):
- Delivers content from nearest server  
- Reduces latency and buffering  

### Edge Delivery:
- Faster streaming using edge locations  

### Adaptive Bitrate Streaming:
- HLS / DASH protocols  
- Adjusts quality based on internet speed  

---

## 5. Storage System

### Distributed Storage:
- Use cloud storage (S3 / Blob)  
- Handles large video data  
- Replicated globally  

---

## 6. Global Scaling Strategy

### Auto Scaling:
- Automatically adjusts resources  

### Load Balancing:
- Distributes traffic evenly  

### Multi-Region Deployment:
- Ensures global access and availability  

---

## 7. CDN & Edge Delivery

- CDN caches content globally  
- Edge servers provide low-latency streaming  

---

## 8. Recommendation System

### AI-Based Recommendation:
- Based on user behavior and history  

### Processing:
- Batch + Real-time processing  

---

## 9. Handling Constraints

| Constraint            | Solution                              |
|----------------------|--------------------------------------|
| High bandwidth       | CDN + Edge delivery                  |
| Global scalability   | Auto-scaling + Multi-region          |
| Zero buffering       | Adaptive streaming                   |
| Large storage        | Distributed cloud storage            |

---

## 10. Conclusion

The OTT platform leverages cloud infrastructure, CDN, distributed storage, and intelligent scaling to deliver high-quality, buffer-free streaming globally.