package com.legon.chinesetranslation;

import com.github.houbb.opencc4j.util.ZhConverterUtil;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

public class OpenCC4JExplore {
    public static void main(String[] args) {
        System.out.println("=== Exploring ZhConverterUtil ===");
        
        // List all public methods
        Method[] methods = ZhConverterUtil.class.getDeclaredMethods();
        System.out.println("\nAvailable methods:");
        for (Method m : methods) {
            System.out.println("  " + m.getName() + " : " + m.getReturnType().getSimpleName());
        }
        
        // Test current conversion
        System.out.println("\n=== Test conversion ===");
        String test = "软件 鼠标 网络 里面 千克";
        System.out.println("Original: " + test);
        System.out.println("To Traditional: " + ZhConverterUtil.toTraditional(test));
        System.out.println("To Simple: " + ZhConverterUtil.toSimple(ZhConverterUtil.toTraditional(test)));
    }
}
