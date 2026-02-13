package udemy.behavioral.chainofresponsibility;

public class HighLevelHandler extends Handler{
    HandlerType type;
    protected HighLevelHandler(HandlerType type) {
         this.type=type;
    }

    @Override
    public void handle(String input, HandlerType type) {
          if(this.type == type)
          {
              System.out.println("Processed by HighLevelHandler");
          }else {
              System.out.println("Passed by HighLevelHandler");
              if(next!=null)
                next.handle(input,type);
              else
                System.out.println("Cannot handle by anyHandler");
          }
    }



}
