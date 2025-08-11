package creational.singleton.logger;

public enum SingleTonLogger {
  INSTANCE;
  public void printMessage(String msg)
  {
      System.out.println(msg);
  }
}
