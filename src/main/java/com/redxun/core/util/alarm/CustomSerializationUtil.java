package com.redxun.core.util.alarm;

import java.io.*;

public class CustomSerializationUtil {

    private CustomSerializationUtil() {
    }

    /**
     * 序列化(对象 -> 字节数组)
     *
     * @param obj 对象
     * @return 字节数组
     */
    public static <T extends Serializable> byte[] serialize(T obj) {
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream();
             ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(obj);
            return bos.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("Error while serializing object", e);
        }
    }

    /**
     * 反序列化(字节数组 -> 对象)
     *
     * @param data 字节数组
     * @param cls  对象类型
     * @param <T>  对象泛型
     * @return 反序列化后的对象
     */
    public static <T extends Serializable> T deserialize(byte[] data, Class<T> cls) {
        try (ByteArrayInputStream bis = new ByteArrayInputStream(data);
             ObjectInputStream ois = new ObjectInputStream(bis)) {
            return cls.cast(ois.readObject());
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Error while deserializing object", e);
        }
    }
}
