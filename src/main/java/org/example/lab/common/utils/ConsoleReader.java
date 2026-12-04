package org.example.lab.common.utils;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * 控制台输入工具：共享一个 {@link Scanner}，提供带重试的整数与字符串读取。
 *
 * @author 课设
 */
public class ConsoleReader {

    private final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

    /**
     * 读取一行字符串（去掉首尾空格）。
     */
    public String readLine(String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine();
        return line == null ? "" : line.trim();
    }

    /**
     * 读取整数，输入非法时提示重读。
     */
    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("请输入有效的数字！");
            }
        }
    }

    /**
     * 读取整数，允许空输入返回默认值。
     */
    public int readIntOr(String prompt, int defaultValue) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim();
        if (line.isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("输入非法，使用默认值 " + defaultValue);
            return defaultValue;
        }
    }

    /**
     * 读取 y/n 确认，默认否。
     */
    public boolean confirm(String prompt) {
        String line = readLine(prompt + " (y/N): ");
        return "y".equalsIgnoreCase(line) || "yes".equalsIgnoreCase(line);
    }
}
