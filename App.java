import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class EmptyListException extends Exception {
}

class NegativeNumberException extends Exception {
  public NegativeNumberException(String inputValue) {
    super("Invalid input: " + inputValue);
  }
}

class ListUtil {
  public static <T extends Number> List<T> sort(List<T> list) {
    ArrayList<T> tempList = new ArrayList(list);

    tempList.sort(new Comparator<T>() {
      @Override
      public int compare(T o1, T o2) {
        if (o1.doubleValue() > o2.doubleValue()) {
          return 1;
        }

        return 0;
      }
    });
    return tempList;
  }
}

class CLIUtil {
  private static Scanner scanner;
  static {
    scanner = new Scanner(System.in);
  }

  public static Number getNumber() throws NegativeNumberException {
    String value = scanner.next();
    try {
      double doubleValue = Double.parseDouble(value);
      if (doubleValue < 0) {
        throw new NegativeNumberException(value);
      }
      return doubleValue;
    } catch (NegativeNumberException e) {
      throw new NegativeNumberException(value);
    } 
  }
}

class CustomList<T extends Number> {
  private List<T> list;

  public CustomList() {
    list = new ArrayList<T>();
  }

  public void add(T value) {
    list.add(value);
  }

  public int size() {
    return list.size();
  }

  public T get(int index) {
    return list.get(index);
  }

  private void validateArrayContent() throws EmptyListException {
    if (list.size() == 0) {
      throw new EmptyListException();
    }
  }

  public T getTenPercentLow() throws EmptyListException {
    validateArrayContent();
    List<T> sortedList = ListUtil.sort(list);
    return get((int) Math.ceil((0.1 * sortedList.size())) - 1);
  }

}

public class App {

  public App() {
    CustomList<Number> customList = new CustomList<Number>();
    int input = -1;
    while (input != 0) {
      try {
        input = menu();
        switch (input) {
          case 1:
            System.out.println("Input your number: ");
            customList.add(CLIUtil.getNumber());
            break;
          case 2:
            System.out.println(customList.getTenPercentLow());
            break;
        }
      } catch (EmptyListException e) {
        System.out.println("List is empty");
      } catch (Exception e) {
        System.out.println(e.getMessage());
      }
    }
  }

  private int menu() throws NegativeNumberException {
    System.out.println("Menu:");
    System.out.println("1. Add new number");
    System.out.println("2. Get 10% Low");
    System.out.println("0. Exit");
    System.out.print("Your choice: ");
    Number input = CLIUtil.getNumber();
    return input.intValue();
  }

  public static void main(String[] args) {
    new App();
  }
}
