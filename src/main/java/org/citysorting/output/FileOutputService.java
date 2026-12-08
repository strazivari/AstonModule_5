package org.citysorting.output;

import org.citysorting.model.City;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

import static java.nio.file.StandardOpenOption.CREATE;
import static java.nio.file.StandardOpenOption.READ;
import static java.nio.file.StandardOpenOption.WRITE;

/**
 * Дописывает список городов и результаты подсчёта в файлы UTF-8.
 *
 * Для сохранения отсортированного списка вызови append(cities, path).
 * Каждый город записывается в формате название;население;год.
 *
 * Для сохранения результата вызови appendCount(target, count, path).
 * Передай искомый город, число совпадений и путь к отдельному файлу.
 * Формат записи название;население;год;число_совпадений.
 *
 * Оба метода возвращают void. Меню сообщает об успешной записи
 * после вызова и показывает сообщение об ошибке при IOException.
 */

public class FileOutputService {
    public void append(List<City> data, Path path) throws IOException {
        writeLines(path, data.stream().map(this::formatCity).toList());
    }

    public void appendCount(City target, long count, Path path) throws IOException {
        if (count < 0) {
            throw new IllegalArgumentException("Количество вхождений должно быть неотрицательным.");
        }
        writeLines(path, List.of(formatCity(target) + ";" + count));
    }

    private String formatCity(City city) {
        //TODO: вернуть эту строку после добавления геттеров в CITY, exception удалить
        //return city.getName() + ";" + city.getPopulation() + ";" + city.getFoundationYear();
        throw new UnsupportedOperationException("Проверь названия геттеров в FileOutputService" +
                "(Закомментирвоанный текст перед этим exception)" +
                " и сравни с названиями в  City,");
    }

    @SuppressWarnings("try")
    private static synchronized void writeLines(Path path, List<String> lines) throws IOException {
        try (FileChannel channel = FileChannel.open(path, CREATE, READ, WRITE);
        FileLock lock = channel.lock()) {
            long end = channel.size();
            try {
                channel.position(end);
                if (!lines.isEmpty() && needsLineBreak(channel, end)) {
                    write(channel, System.lineSeparator());
                }
                for (String line : lines) {
                    write(channel, line + System.lineSeparator());
                }
            } catch (IOException exception) {
                try {
                    channel.truncate(end);
                } catch (IOException rollbackFailure) {
                    exception.addSuppressed(rollbackFailure);
                }
                throw exception;
            }
        }
    }

    private static boolean needsLineBreak(FileChannel channel, long end) throws IOException {
        if (end == 0) {
            return false;
        }

        ByteBuffer lastByte = ByteBuffer.allocate(1);
        channel.read(lastByte, end -1);
        byte value = lastByte.get(0);
        return value != '\n' && value != '\r';
    }
    private static void write(FileChannel channel, String text) throws IOException {
        ByteBuffer bytes = StandardCharsets.UTF_8.encode(text);
    while (bytes.hasRemaining()) {
        channel.write(bytes);
    }
    }
}
