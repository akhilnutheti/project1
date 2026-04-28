package com.karolium.metadata.logging;

import org.slf4j.Marker;
import org.slf4j.MarkerFactory;

public final class LogMarker {
  protected LogMarker() {
    super();
  }

  public static final Marker ENTRY = MarkerFactory.getMarker("Entering:");

  public static final Marker EXIT = MarkerFactory.getMarker("Exiting:");

}
