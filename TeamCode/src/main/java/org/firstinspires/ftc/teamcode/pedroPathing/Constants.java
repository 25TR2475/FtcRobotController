package org.firstinspires.ftc.teamcode.pedroPathing;

import android.database.MergeCursor;

import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.ftc.FollowerBuilder;
import com.pedropathing.ftc.drivetrains.MecanumConstants;
import com.pedropathing.ftc.localization.Encoder;
import com.pedropathing.ftc.localization.constants.DriveEncoderConstants;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathConstraints;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {

    public static FollowerConstants followerConstants = new FollowerConstants()
            .mass(6.5);


    public static MecanumConstants driveConstants = new MecanumConstants()
            .maxPower(1)
            .rightFrontMotorName("rightFront")
            .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
            .rightRearMotorName("rightBack")
            .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD)
            .leftFrontMotorName("leftFront")
            .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
            .leftRearMotorName("leftBack")
            .leftRearMotorDirection(DcMotorSimple.Direction.FORWARD);

    public static PathConstraints pathConstraints = new PathConstraints(0.99, 100, 1, 1);
    public static Follower createFollower(HardwareMap hardwareMap)
    {
        return new FollowerBuilder(followerConstants, hardwareMap)
                .driveEncoderLocalizer(encoderConstants)
                .pathConstraints(pathConstraints)
                .mecanumDrivetrain(driveConstants)
                .build();
    }

    public static DriveEncoderConstants encoderConstants = new DriveEncoderConstants()
            .rightFrontMotorName("rightFront")
            .rightFrontEncoderDirection(Encoder.FORWARD)
            .rightRearMotorName("rightBack")
            .rightRearEncoderDirection(Encoder.FORWARD)
            .leftFrontMotorName("leftFront")
            .leftFrontEncoderDirection(Encoder.REVERSE)
            .leftRearMotorName("leftBack")
            .leftRearEncoderDirection(Encoder.FORWARD)

            .robotLength(16.65)
            .robotWidth(17.3)

            .forwardTicksToInches(1)
            .strafeTicksToInches(1)
            .turnTicksToInches(1);




}
