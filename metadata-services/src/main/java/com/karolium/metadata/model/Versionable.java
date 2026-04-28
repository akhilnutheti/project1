package com.karolium.metadata.model;


import java.util.Set;

/**
 * Interface providing versioning and archiving capabilities.
 * When a metadata object is updated, the previous version can be
 * archived and a new version number issued.
 */
public interface Versionable {

    Set<? extends Versionable> getArchivedVersions();

    void setArchivedVersions(Set<? extends Versionable> archivedVersions);

    int getCurrentVersion();

    /** Archive the current state and return the incremented version number. */
    int archiveIncrementAndGet();
}

