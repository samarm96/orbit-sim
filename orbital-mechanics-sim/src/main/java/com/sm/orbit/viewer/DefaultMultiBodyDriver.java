package com.sm.orbit.viewer;

import java.util.List;

import com.sime.io.DataSource;
import com.sime.temporal.FixedStepSimulationClock;
import com.sime.viewer.SimulationContext;
import com.sm.orbit.model.MultiBodyAstroModel;
import com.sm.orbit.systems.MultiBodyNewtonianGravitySystem;

public final class DefaultMultiBodyDriver extends OrbitalMechanicsSimDriver {

    public DefaultMultiBodyDriver(DataSource<OrbitSimSpec> source) {
        super(new SimulationContext<OrbitSimSpec>(
                new MultiBodyAstroModel(),
                List.of(new MultiBodyNewtonianGravitySystem()),
                List.of(),
                new FixedStepSimulationClock(),
                source)
            );
        
    }

    public DefaultMultiBodyDriver(DataSource<OrbitSimSpec> source, double dt) {
        super(new SimulationContext<OrbitSimSpec>(
                new MultiBodyAstroModel(),
                List.of(new MultiBodyNewtonianGravitySystem()),
                List.of(),
                new FixedStepSimulationClock(dt),
                source)
            );
        
    }
}
