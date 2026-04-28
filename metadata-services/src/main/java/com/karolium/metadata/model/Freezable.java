package com.karolium.metadata.model;

/**
 * Interface that provides freeze/unfreeze semantics for metadata objects.
 * A frozen object cannot be modified. "ByRecaster" variants allow system-level
 * freeze operations that are separate from user-initiated freezes.
 */
public interface Freezable {

    /** Freeze this object on behalf of the recaster (system). */
    void freezeByRecaster();

    /** Unfreeze this object on behalf of the recaster (system). */
    void unfreezeByRecaster();

    /** Freeze this object on behalf of the user. */
    void freeze();

    /** Unfreeze this object on behalf of the user. */
    void unFreeze();

    /** Returns true if this object is frozen by either the user or the recaster. */
    boolean isFrozenByUserOrRecaster();
}
