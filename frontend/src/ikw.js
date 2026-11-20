export function formatPrice(value) {
  if (!value) return "0";
  return parseFloat(value).toLocaleString();
}
