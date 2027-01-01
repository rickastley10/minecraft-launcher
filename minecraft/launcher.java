import java.util.Scanner;
import java.io.IOException;
public class launcher {
  public static void main(String args[]) throws IOException, InterruptedException {
    Scanner scanner = new Scanner(System.in);

    

    System.out.println("   -= | The Minecraft Launcher | =-   ");
    System.out.println("|= what version to launch?");
    System.out.println("|= (1) Alpha 1.2.3_09 (no SHA1)");
    System.out.println("|= (2) Beta 1.5_01 (no SHA1)");
    
    String ver = scanner.nextLine();
    
    System.out.println("|= what OS?");
    System.out.println("|= (1) windows");
    System.out.println("|= (2) linux");
    System.out.println("|= (3) unknown");
    System.out.println("|= (4) mac OS (unstable)");

    String os = scanner.nextLine();

    if(ver.equals("1")){
      if(os.equals("1")){
        ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "startA.bat");
        pb.inheritIO();
        Process p = pb.start();
        p.waitFor();
      }
      else if(os.equals("2")||os.equals("3")||os.equals(4)){
        ProcessBuilder pb = new ProcessBuilder("./startA.sh");
        pb.inheritIO();
        pb.start().waitFor();
      }
    }


    if(ver.equals("2")){
      if(os.equals("1")){
        ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "startB.bat");
        pb.inheritIO();
        Process p = pb.start();
        p.waitFor();
      }
      else if(os.equals("2")||os.equals("3")||os.equals(4)){
        ProcessBuilder pb = new ProcessBuilder("./startB.sh");
        pb.inheritIO();
        pb.start().waitFor();
      }
    }
  }
}