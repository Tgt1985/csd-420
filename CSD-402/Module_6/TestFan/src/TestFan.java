    // Test cases. *Must wait until all arguments are laid out in order to create tests*
    public class TestFan {
        public static void main(String[] args) {
        
    
        Fan fan_1 = new Fan();
            fan_1.fanPowerOn(On);    
            fan_1.fanSpeed(3);
            fan_1.fanRadius(10);
            fan_1.fanColor(Red);
        Fan fan_2 = new Fan();
            fan_2.fanPowerOn(off);
            fan_2.fanSpeed(0);
            fan_2.fanRadius(5);
            fan_2.fanColor(Yellow);    


        System.out.println("Fan 1's Power is: " + fanPowerOn + "," + "the fan speed is set at " + fanSpeed + "," + " the Radius of this fan is " + fanRadius + " and the color of this fan is " + fanColor);   
        
        
    }    
