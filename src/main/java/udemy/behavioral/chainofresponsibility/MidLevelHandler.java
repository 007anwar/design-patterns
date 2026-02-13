package udemy.behavioral.chainofresponsibility;

public class MidLevelHandler extends Handler{
    HandlerType type;
    protected MidLevelHandler(HandlerType type) {
         this.type=type;
    }

    @Override
    public void handle(String input, HandlerType type) {
          if(this.type == type)
          {
              System.out.println("Processed by MidLevelHandler");
          }else {
              System.out.println("Passed by MidLevelHandler");
              if(next!=null)
                  next.handle(input,type);
              else
                 System.out.println("Cannot handle by anyHandler");
          }
    }



}
