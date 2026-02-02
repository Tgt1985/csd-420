




// Class declaration
public class Fan {
    
    // Speed Constants
    public static final int STOPPED = 0;
    public static final int SLOW = 1;
    public static final int MEDIUM = 2;
    public static final int FAST = 3;
    


    // Private fields

    private Boolean fanPowerOn;
    private int fanSpeed;
    private int fanRadius;
    private String fanColor;

    // Fan defaults

    public Fan() {
        this.fanPowerOn = false;
        this.fanSpeed = STOPPED;
        this.fanRadius = 6;
        this.fanColor = "White";

    }

    // Fan Arguments
    public Fan(boolean fanPowerOn, int fanSpeed, int fanRadius, String fanColor) {
        this.fanPowerOn = fanPowerOn;
        this.fanSpeed = fanSpeed;
        this.fanRadius = fanRadius;
        this.fanColor = fanColor;
    }


   // Methods

    public boolean isFanPowerOn() {
        return fanPowerOn;
    }

    public void setFanPowerOn() {
        this.fanPowerOn = fanPowerOn;
    }

    public int getFanSpeed() {
        return fanSpeed;
    }

    public void setFanSpeed() {
        this.fanSpeed = fanSpeed;
    }

    public int getFanRadius() {
        return fanRadius;
    }

    public int setFanRadius() {
        this.fanRadius = fanRadius;
        return fanRadius;
    }

    public String getFanColor() {
        return fanColor;
    }

    public void setFanColor() {
        this.fanColor = fanColor;
    }

    // toString method
    public String toString() {
        if (fanPowerOn) {
            return "Fan is on at Speed " + fanSpeed + "," + "the fan has a radius of: " + fanRadius + " inches, and this fan is " + fanColor;
        }
            else {
            return "The fan is off. The fan has a radius of: " + fanRadius + " inches, and this fan is " + fanColor;
            }
    }    
        
}



    // Test cases. *Must wait until all arguments are laid out in order to create tests*
    public class TestFan extends Fan {
        public static void main(String[] args) {
        
    
        Fan TestFan = new TestFan();
            TestFan_1.fanPowerOn();    
            TestFan_1.fanSpeed();
            TestFan_1.fanRadius();
            TestFan_1.fanColor();
            TestFan = new Fan();
            TestFan_2.fanPowerOn();
            TestFan_2.fanSpeed();
            TestFan_2.fanRadius();
            TestFan_2.fanColor();    


        System.out.println("Fan 1's Power is: " + fanPowerOn + "," + "the fan speed is set at " + fanSpeed + "," + "the Radius of this fan is " + fanRadius + "and the color of this fan is " + fanColor);    


    }
}   
