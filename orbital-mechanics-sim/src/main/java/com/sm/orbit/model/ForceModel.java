package com.sm.orbit.model;

import com.sm.orbit.components.Vector2;

public interface ForceModel {
    
    public Vector2 gravitationalAcceleration(Vector2 pos1, Vector2 pos2, double mass2);

}
