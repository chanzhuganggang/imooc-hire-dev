package com.imooc.pojo.mo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;

/**
 * HR浏览的简历记录
 */
@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Document("hr_read_resume_record")
public class HrReadResumeRecordMO {

    @Id
    private String id;

    @Field("hr_id")
    private String hrId;

    @Field("resume_expect_id")
    private String resumeExpectId;

    @Field("create_time")
    private LocalDateTime createTime;

}
