package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.CubeConstants;

public class CubeSystem extends SubsystemBase {
    private SparkMax wrist;
    private SparkMax moto1, moto2;
    
    public static final SparkMaxConfig config_wrist = new SparkMaxConfig();
    public static final SparkMaxConfig config_moto1 = new SparkMaxConfig();
    public static final SparkMaxConfig config_moto2 = new SparkMaxConfig();

    public CubeSystem() {
        wrist = new SparkMax(CubeConstants.kWristMotorId, MotorType.kBrushless);
        moto1 = new SparkMax(CubeConstants.kIntakePrimaryMotorId, MotorType.kBrushless);
        moto2 = new SparkMax(CubeConstants.kIntakeSecondaryMotorId, MotorType.kBrushless);
    
        config_wrist
        .idleMode(CubeConstants.kWristIdleMode)
        .smartCurrentLimit(CubeConstants.kWristCurrentLimit);
        config_moto1
        .idleMode(CubeConstants.kIntakeIdleMode)
        .smartCurrentLimit(CubeConstants.kIntakeCurrentLimit);
        config_moto2
        .follow(CubeConstants.kIntakePrimaryMotorId, true)
        .idleMode(CubeConstants.kIntakeIdleMode)
        .smartCurrentLimit(CubeConstants.kIntakeCurrentLimit);

        wrist.configure(config_wrist, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        moto1.configure(config_moto1, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        moto2.configure(config_moto2, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    }

    public void setSpeed(double speed) {
        moto1.set(speed);
    }

    public void stop() {
        moto1.set(0);
    }
}
