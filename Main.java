import static java.lang.Math. *;

public class Main{
    // функция для проверки элемента на его наличии в списке
    public static boolean contains(long[] arr, long num) {
        boolean res = false;
        for (long el : arr) {
            if (el == num) {
                res = true;
                break;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        // создаем массив c из переменных типа long
        long[] z = new long[8];
        // заполняем его нечётными числами от 3 до 17 в порядке возрастания
        for (int i=0; i<8; i++) {
            if (i % 2 != 0) {
                z[i] = i;
            }
        }
        // создаем массив x из переменных типа double
        double[] x = new double[10];
        // задаем константы для генерации рандомных чисел
        final double MIN = -6.0;
        final double MAX = 12.0;
        // заполняем массив
        for (int i=0; i<10; i++){
            x[i]=(random() * (MAX-MIN)) + MIN;
        }
        // создаем и инициализируем массив переменных типа long для проверки
        long[] checkSet = {3,11,13,15};
        // создаем двумерный массив типа double и заполняем его по формулам
        double[][] array = new double[8][10];
        for (int i=0; i<8*10; i++){
            int row = i/10;
            int column = i%10;
            if (z[row] == 9) array[row][column] = sin( (pow((3*(x[column]-1)/2),3))/(0.25+log(abs(x[column]))) );
            else if (contains(checkSet,z[row])) array[row][column] = log(pow( (pow(cos(x[column]),2)/2),2 ));
            else array[row][column] = tan(pow(E,   (pow(((2.0/3.0)/  pow(x[column],(0.5/x[column]))),3))  ));
        }
        //выводим итоговый массив
        for (int i=0; i<10*8; i++){
            int row = i/10;
            int column = i%10;
            System.out.printf("%6.3f", array[row][column]);
            if ((i+1)%10==0) System.out.println();

        }
    }
}

