package com.stockmarket;
public class Stock {
    private final String symbol;
    private final String name;
    private final double initialPrice;

public Stock(String symbol, String name, double initialPrice){
    this.symbol = symbol;
    this.name = name;
    this.initialPrice = initialPrice;
}
public String getSymbol(){
    return symbol;
}
public String getName(){
    return name;
}
public double getInitialPrice(){
    return initialPrice;
}

    public boolean equals(Object o){
    if (this == o){
        return true;
    }
    if (!(o instanceof Stock)){
        return false;
    }
    Stock other = (Stock) o;
    return this.symbol.equals(other.symbol);
}
 public int hashCode() {
     return symbol.hashCode();
 }
}