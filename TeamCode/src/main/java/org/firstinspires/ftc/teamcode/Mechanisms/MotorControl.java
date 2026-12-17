package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

@TeleOp
public class MotorControl extends OpMode{

    private DcMotorEx LFmotor;
    private DcMotorEx LBmotor;
    private DcMotorEx RFmotor;
    private DcMotorEx RBmotor;

    private DcMotorEx IntakeMotor;

    @Override
    public void init(){

    }


    public void init2(HardwareMap hwMap){
        LFmotor = hwMap.get(DcMotorEx.class, "leftFront");
        LFmotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        LBmotor = hwMap.get(DcMotorEx.class, "leftBack");
        LBmotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        RFmotor = hwMap.get(DcMotorEx.class, "rightFront");
        RFmotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        RBmotor = hwMap.get(DcMotorEx.class, "rightBack");
        RBmotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        IntakeMotor = hwMap.get(DcMotorEx.class, "IntakeMotor");
        IntakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    @Override
    public void loop(){

    }

    public void Intake(double speed){
        IntakeMotor.setPower(speed);
    }

    public void Motor(double speedY, double speedX, double rotation, boolean boost){
        speedY = -speedY;
        double LF = -(speedY + speedX) / 2;
        double LB = (speedY - speedX) / 2;
        double RF = (speedY - speedX) / 2;
        double RB = (speedY + speedX) / 2;

        if(rotation != 0){
            LF = (LF - rotation) / 2;
            LB = (LB + rotation) / 2;
            RF = (RF - rotation) / 2;
            RB = (RB - rotation) / 2;
        }

        if(boost){
            double Max = Math.max(Math.max(Math.abs(LF),Math.abs(LB)),Math.max(Math.abs(RF),Math.abs(RB)));
            LF *= 1/Max;
            LB *= 1/Max;
            RF *= 1/Max;
            RB *= 1/Max;
        }


        LFmotor.setPower(LF);
        LBmotor.setPower(LB);
        RFmotor.setPower(RF);
        RBmotor.setPower(RB);
    }
}