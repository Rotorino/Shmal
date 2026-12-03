package ru.rotorino.shmal.hw33;
public class CountryInfo {
    private final String country, capital;
    public CountryInfo(String country, String capital) { this.country = country; this.capital = capital; }
    public String getCountry() { return country; } public String getCapital() { return capital; }
    public String toString() { return country + " - " + capital; }
}
