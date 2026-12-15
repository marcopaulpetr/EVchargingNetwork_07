package org.example;

import java.util.ArrayList;
import java.util.List;

/** Manages all sites of the network. */
public class SiteManager {
    private static final SiteManager INSTANCE = new SiteManager();

    private final List<Site> sites;

    private SiteManager() {
        this.sites = new ArrayList<>();
    }

    public static SiteManager getInstance() {
        return INSTANCE;
    }

    public Site createSite(Site site) {
        sites.add(site);
        return site;
    }

    public Site readSite(String siteId) {
        return sites.stream().filter(s -> s.getSiteId().equals(siteId)).findFirst().orElse(null);
    }

    /** Copies name and address of the given site into the existing site with the same id. */
    public boolean updateSite(Site site) {
        Site existing = (site == null) ? null : readSite(site.getSiteId());
        if (existing == null) return false;
        existing.setName(site.getName()).setAddress(site.getAddress());
        return true;
    }

    public boolean deleteSite(String siteId) {
        Site existing = readSite(siteId);
        return existing != null && sites.remove(existing);
    }

    public List<Site> readAll() {
        return List.copyOf(sites);
    }

    /** Empties this manager (used before every scenario). */
    public SiteManager clear() {
        sites.clear();
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Sites:");
        for (Site site : sites) sb.append("\n  ").append(site);
        return sb.toString();
    }
}