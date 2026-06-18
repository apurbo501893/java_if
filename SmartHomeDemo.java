interface RemoteControl{
    void turnOn();
}
interface Monitorable{
    void showStatus();
}

class SmartLight implements RemoteControl,Monitorable{
    private boolean isOn = false;
    @Override
    public void turnOn()
    {
        isOn = true;
        System.out.println("SmartLight is turn on");
    }
    @Override
    public void showStatus(){
        if (isOn) {
            System.out.println("Status: SmartLight is currently On");
        }else{
            System.out.println("Status: Smartlight is currently off");
        }
    }
}
public class SmartHomeDemo {
    public static void main(String[] args) {
        SmartLight light = new SmartLight();

        light.showStatus();
        light.turnOn();
        light.showStatus();
    }
}
