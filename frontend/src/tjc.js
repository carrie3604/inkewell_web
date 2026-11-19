// 金額千分位格式化工具 (例如 58600 -> 58,600)
export function formatPrice(value) {
  if (!value) return "0";
  return parseFloat(value).toLocaleString();
}
