package udemy.behavioral.chainofresponsibility;

public class LowLevelHandler extends Handler{
    HandlerType type;
    protected LowLevelHandler(HandlerType type) {
         this.type=type;
    }

    @Override
    public void handle(String input, HandlerType type) {
          if(this.type == type)
          {
              System.out.println("Processed by LowLevelHandler");
          }else {
              System.out.println("Passed by LowLevelHandler");
              if(next!=null)
                  next.handle(input,type);
              else
                 System.out.println("Cannot handle by anyHandler");
          }
    }



}
