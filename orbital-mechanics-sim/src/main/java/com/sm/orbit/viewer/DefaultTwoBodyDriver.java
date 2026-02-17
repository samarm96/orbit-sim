package com.sm.orbit.viewer;

import java.util.List;

import com.sime.io.DataSource;
import com.sime.temporal.FixedStepSimulationClock;
import com.sime.viewer.SimulationContext;
import com.sm.orbit.model.TwoBodyAstroModel;
import com.sm.orbit.systems.TwoBodyNewtonianGravitySystem;

public final class DefaultTwoBodyDriver extends OrbitalMechanicsSimDriver {

    public DefaultTwoBodyDriver(DataSource<OrbitSimSpec> source) {
        super(new SimulationContext<OrbitSimSpec>(
            new TwoBodyAstroModel(),
            List.of(new TwoBodyNewtonianGravitySystem()),
            List.of(),
            new FixedStepSimulationClock(),
            source));
        
    }

    public DefaultTwoBodyDriver(DataSource<OrbitSimSpec> source, double dt) {
        super(new SimulationContext<OrbitSimSpec>(
            new TwoBodyAstroModel(),
            List.of(new TwoBodyNewtonianGravitySystem()),
            List.of(),
            new FixedStepSimulationClock(dt),
            source));
        
    }

}
