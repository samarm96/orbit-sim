package com.sm.orbit.viewer;

import com.sime.viewer.BodyView;

public record GravitationalBodyView(
        double id,
        double x,
        double y,
        double vx,
        double vy,
        double mass) implements BodyView {
    
}
