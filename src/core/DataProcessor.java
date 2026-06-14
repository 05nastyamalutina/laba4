package core;

import java.util.ArrayList;
import java.util.List;

public class DataProcessor {

    public static List<Integer> processData(List<Integer> list) {

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i) % 2 == 0) {

                int j = i;

                while (j > 0 && list.get(j - 1) % 2 != 0) {

                    Integer temp = list.get(j);
                    list.set(j, list.get(j - 1));
                    list.set(j - 1, temp);

                    j--;
                }
            }
        }

        return list;
    }

    public static String[] processPipeline(String[] input) {

        List<Integer> numbers = new ArrayList<>();

        // строки -> числа
        for (String s : input) {
            try {
                numbers.add(Integer.parseInt(s.trim()));
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: " + s);
            }
        }

        // обработка
        List<Integer> result = processData(numbers);

        // числа -> строки
        String[] output = new String[result.size()];

        for (int i = 0; i < result.size(); i++) {
            output[i] = String.valueOf(result.get(i));
        }

        return output;
    }
}
