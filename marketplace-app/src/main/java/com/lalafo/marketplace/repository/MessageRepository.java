package com.lalafo.marketplace.repository;

import com.lalafo.marketplace.entity.Message;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {
  List<Message> findBySenderIdAndReceiverIdOrSenderIdAndReceiverIdOrderByCreatedAtAsc(Long s1, Long r1, Long s2, Long r2);
}
