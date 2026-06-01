package com.axin.maillogin.common.utils;

public class SnowFlake {

  // 起始時間 (2023-01-01)
  private final long twepoch = 1672531200000L;

  // 避免隱式轉換 定義時應該直接將型別定義為 long 而非 int
  private final long workerIdBits = 5L;
  private final long datacenterIdBits = 5L;
  private final long sequenceBits = 12L;

  private final long maxWorkerId = ~(-1L << workerIdBits);
  private final long maxDatacenterId = ~(-1L << datacenterIdBits);

  private final long workerIdShift = sequenceBits;
  private final long datacenterIdShift = sequenceBits + workerIdBits;
  private final long timestampLeftShift = sequenceBits + workerIdBits + datacenterIdBits;

  private final long sequenceMask = ~(-1L << sequenceBits);

  private long workerId;
  private long datacenterId;
  private long sequence = 0L;
  private long lastTimestamp = -1L;

  public SnowFlake(long workerId, long datacenterId) {
    if (workerId > maxWorkerId || workerId < 0) {
      throw new IllegalArgumentException("workerId 超出範圍");
    }

    if (datacenterId > maxDatacenterId || datacenterId < 0) {
      throw new IllegalArgumentException("datacenterId 超出範圍");
    }

    this.workerId = workerId;
    this.datacenterId = datacenterId;
  }

  // 保證只有一個 thread, 避免 sequence 被多執行緒更改
  public synchronized long getId() {
    long timestamp = timeGen();

    if (timestamp < lastTimestamp) {
      throw new RuntimeException("時鐘回退，拒絕產生ID");
    }

    if (lastTimestamp == timestamp) {
      sequence = (sequence + 1) & sequenceMask;

      if (sequence == 0) {
        timestamp = tilNextMillis(lastTimestamp);
      }
    } else {
      sequence = 0L;
    }

    lastTimestamp = timestamp;

    return ((timestamp - twepoch) << timestampLeftShift)
            | (datacenterId << datacenterIdShift)
            | (workerId << workerIdShift)
            | sequence;
  }

  private long tilNextMillis(long lastTimestamp) {
    long timestamp = timeGen();
    while (timestamp <= lastTimestamp) {
      timestamp = timeGen();
    }
    return timestamp;
  }

  private long timeGen() {
    return System.currentTimeMillis();
  }
}
