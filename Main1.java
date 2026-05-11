interface Camera {
    void click();
}
interface MusicPlayer{
    void playMusic();
}
class Phone implements Camera, MusicPlayer{
    public void click(){
        System.out.println("Photo clicked");
    }
    public void playMusic(){
        System.out.println("Music playing");
    }
}
public class Main1{
    public static void main(String[] args) {
        Phone p1 = new Phone();
        p1.click();
        p1.playMusic();
    }
}