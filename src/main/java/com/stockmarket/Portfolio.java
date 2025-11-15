package com.stockmarket;
public class Portfolio {
    private double cash;
    private StockHolding[] holdings;
    private int holdingsCount;

    public Portfolio(double initialCash){
        this.cash = initialCash;
        this.holdings = new StockHolding[10];
        this.holdingsCount = 0;
    }
    public void addStock(Stock stock, int quantity) {
    double totalPrice = stock.getInitialPrice() * quantity;
    if (totalPrice > cash) {
        return;
    }
    for (int i = 0; i < holdingsCount; i++) {
        if (holdings[i].getStock().equals(stock)) {
            holdings[i].addQuantity(quantity);
            return;
        }
    }

    if (holdingsCount < holdings.length) {
        holdings[holdingsCount++] = new StockHolding(stock, quantity);
    }
}
    public double calculateStockValue(){
        double stockValue = 0.0;
        for (int i = 0; i < holdingsCount; i++){
            double value = holdings[i].getStock().getInitialPrice();
            int quantity = holdings[i].getQuantity();
            stockValue += value * quantity;
        }
        return stockValue;
    }
public double calculateTotalValue() {
    double stockValue = 0.0;
    for (int i = 0; i < holdingsCount; i++) {
        double value = holdings[i].getStock().getInitialPrice();
        int quantity = holdings[i].getQuantity();
        stockValue += value * quantity;
    }
    double cash = getCash();
    return stockValue + cash;
}

    public double getCash() {
        return cash;
    }

    public int getHoldingsCount() {
        return holdingsCount;
    }
    public int getStockQuantity(Stock stock){
        int stockQuantity = 0;
        for (int i = 0; i < holdingsCount; i++){
            if (holdings[i].getStock().equals(stock)){
                stockQuantity += holdings[i].getQuantity();
            }
        }
        return stockQuantity;
    }
    public StockHolding[] getHoldings() {
        return holdings;
    }
    protected static class StockHolding {
        private Stock stock;
        private int quantity;
    
    public StockHolding(Stock stock, int quantity){
        this.stock = stock;
        this.quantity = quantity;
    }

        public Stock getStock() {
            return stock;
        }
        public void addQuantity(int q) {
            this.quantity += q;
}
        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }}