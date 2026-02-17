package com.sm.orbit.viewer;

import com.sm.orbit.components.Mass;
import com.sm.orbit.components.Vector2;

public record Planet(Vector2 position, Vector2 velocity, Mass mass) {
    
}
