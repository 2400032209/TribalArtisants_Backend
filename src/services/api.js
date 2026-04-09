const BASE_URL = "http://localhost:8080/api";

export const loginUser = async (data) => {
  const response = await fetch(`${BASE_URL}/auth/login`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(data),
  });
  return response.json();
};

export const getProducts = async () => {
  const response = await fetch(`${BASE_URL}/products`);
  return response.json();
};

export const getArtisanProducts = async (artisanId) => {
  const response = await fetch(`${BASE_URL}/products/artisan/${artisanId}`);
  return response.json();
};

export const addProduct = async (artisanId, product) => {
  const response = await fetch(`${BASE_URL}/products/artisan/${artisanId}`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(product),
  });
  return response.json();
};

export const deactivateProduct = async (id) => {
  const response = await fetch(`${BASE_URL}/products/${id}/deactivate`, {
    method: "PUT",
  });
  return response.json();
};

export const addToCart = async (customerId, productId) => {
  const response = await fetch(`${BASE_URL}/cart/${customerId}/${productId}`, {
    method: "POST",
  });
  return response.json();
};

export const getCart = async (customerId) => {
  const response = await fetch(`${BASE_URL}/cart/${customerId}`);
  return response.json();
};

export const increaseCartQty = async (cartItemId) => {
  const response = await fetch(`${BASE_URL}/cart/${cartItemId}/increase`, {
    method: "PUT",
  });
  return response.json();
};

export const decreaseCartQty = async (cartItemId) => {
  const response = await fetch(`${BASE_URL}/cart/${cartItemId}/decrease`, {
    method: "PUT",
  });
  return response.json();
};

export const removeCartItem = async (cartItemId) => {
  await fetch(`${BASE_URL}/cart/${cartItemId}`, {
    method: "DELETE",
  });
};

export const addToWishlist = async (customerId, productId) => {
  const response = await fetch(`${BASE_URL}/wishlist/${customerId}/${productId}`, {
    method: "POST",
  });
  return response.json();
};

export const getWishlist = async (customerId) => {
  const response = await fetch(`${BASE_URL}/wishlist/${customerId}`);
  return response.json();
};

export const checkoutOrder = async (customerId, data) => {
  const response = await fetch(`${BASE_URL}/orders/checkout/${customerId}`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(data),
  });
  return response.json();
};

export const getCustomerOrders = async (customerId) => {
  const response = await fetch(`${BASE_URL}/orders/customer/${customerId}`);
  return response.json();
};