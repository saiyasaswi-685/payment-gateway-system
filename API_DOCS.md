# Payment Gateway API Documentation

## 1. Authentication
All merchant requests must include the following headers:
- `X-Api-Key`: Your Merchant API Key
- `X-Api-Secret`: Your Merchant API Secret

## 2. Create Order
**POST** `/api/v1/orders`
**Request Body:**
```json
{
  "amount": 1000,
  "currency": "INR"
}