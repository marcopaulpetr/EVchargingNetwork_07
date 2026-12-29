package org.example;


/** A site (location) of the charging network with its charging points. */
public class Site {
    private final String siteId;
    private String name;
    private String address;

    public Site(String siteId) {
        this.siteId = siteId;
    }

    public String getSiteId() {
        return siteId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public Site setName(String name) {
        this.name = name;
        return this;
    }

    public Site setAddress(String address) {
        this.address = address;
        return this;
    }

    @Override
    public String toString() {
        return siteId + ": " + name + " (" + address + ")";
    }
}