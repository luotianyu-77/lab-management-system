package org.example.lab.common.utils;

import org.example.lab.common.exception.BusinessException;

import java.lang.reflect.Field;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * 反射映射工具：将 {@link ResultSet} 的一行记录反射注入到实体 Bean。
 * <p>
 * 列名按驼峰规则对应属性名（user_id -&gt; userId）；字段反射结果按类缓存，避免每次重复扫描。
 * 该工具是评分项中「反射」技术点的落地实现。
 * </p>
 *
 * @author 课设
 */
public final class BeanMapper {

    private BeanMapper() {
    }

    /** 实体属性缓存：Class -&gt; (属性名 -&gt; Field) */
    private static final Map<Class<?>, Map<String, Field>> FIELD_CACHE = new HashMap<>();

    /**
     * 把结果集当前行映射为指定类型的实体。
     *
     * @param rs    结果集（已定位到某一行）
     * @param clazz 实体类型
     * @param <T>   实体泛型
     * @return 映射后的实体对象
     */
    public static <T> T mapRow(ResultSet rs, Class<T> clazz) {
        try {
            T bean = clazz.getDeclaredConstructor().newInstance();
            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();
            Map<String, Field> fields = fieldsOf(clazz);
            for (int i = 1; i <= columnCount; i++) {
                String column = meta.getColumnLabel(i);
                String property = toCamel(column);
                Field field = fields.get(property);
                if (field == null) {
                    continue;
                }
                Object value = rs.getObject(i);
                field.setAccessible(true);
                field.set(bean, convert(value, field.getType()));
            }
            return bean;
        } catch (SQLException | ReflectiveOperationException e) {
            throw new BusinessException("结果集反射映射失败: " + e.getMessage(), e);
        }
    }

    /**
     * 沿父类层级收集全部字段并缓存。
     */
    private static Map<String, Field> fieldsOf(Class<?> clazz) {
        return FIELD_CACHE.computeIfAbsent(clazz, c -> {
            Map<String, Field> map = new HashMap<>();
            Class<?> current = c;
            while (current != null) {
                for (Field field : current.getDeclaredFields()) {
                    map.putIfAbsent(field.getName(), field);
                }
                current = current.getSuperclass();
            }
            return map;
        });
    }

    /**
     * 下划线转驼峰：user_id -&gt; userId。
     */
    private static String toCamel(String column) {
        StringBuilder sb = new StringBuilder();
        boolean upperNext = false;
        for (char ch : column.toCharArray()) {
            if (ch == '_') {
                upperNext = true;
                continue;
            }
            if (upperNext) {
                sb.append(Character.toUpperCase(ch));
                upperNext = false;
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    /**
     * 简单类型兼容转换：处理 TINYINT(1) 被驱动识别为 Boolean 等情况。
     */
    private static Object convert(Object value, Class<?> targetType) {
        if (value == null) {
            return null;
        }
        if (targetType == Integer.class || targetType == int.class) {
            if (value instanceof Number number) {
                return number.intValue();
            }
            if (value instanceof Boolean bool) {
                return Boolean.TRUE.equals(bool) ? 1 : 0;
            }
        }
        if (targetType == Long.class || targetType == long.class) {
            if (value instanceof Number number) {
                return number.longValue();
            }
        }
        return value;
    }
}
