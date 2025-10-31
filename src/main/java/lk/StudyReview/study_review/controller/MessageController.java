package lk.StudyReview.study_review.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Null;
import lk.StudyReview.study_review.dto.common.APIResponse;
import lk.StudyReview.study_review.dto.request.MessageDetailsDto;
import lk.StudyReview.study_review.dto.response.MessageResponseDto;
import lk.StudyReview.study_review.dto.response.MessageUserDto;
import lk.StudyReview.study_review.dto.response.UserSuggestionDto;
import lk.StudyReview.study_review.model.Message;
import lk.StudyReview.study_review.service.MessageService;
import lk.StudyReview.study_review.utils.enums.ResponseCode;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/message")
@CrossOrigin(origins = "http://localhost:4200")
public class MessageController {
    private final MessageService messageService;

    @PostMapping
    @PreAuthorize("hasAnyRole('TEACHER','STUDENT')")
    public ResponseEntity<APIResponse<Null>> createMessage(@Valid  @RequestBody MessageDetailsDto messageDetailsDto) {
        messageService.sendMessage(messageDetailsDto);
        return ResponseEntity.ok(new APIResponse<>(ResponseCode.SUCCESS));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER','STUDENT')")
    public ResponseEntity<APIResponse<ArrayList<MessageUserDto>>> getAllMessageUsers(@PathVariable Long id) {
        ArrayList<MessageUserDto> messageResponseDto = messageService.getAllMessageUsers(id);
        return ResponseEntity.ok(new APIResponse<>(ResponseCode.SUCCESS, messageResponseDto));
    }

    @GetMapping(value = "/get-all-messages")
    @PreAuthorize("hasAnyRole('TEACHER','STUDENT')")
    public ResponseEntity<APIResponse<List<MessageResponseDto>>> getAllMessages(
            @RequestParam Long currentUserId,
            @RequestParam Long partnerUserId) {

        List<MessageResponseDto> allMessages = messageService.getAllMessagess(currentUserId, partnerUserId);
        return ResponseEntity.ok(new APIResponse<>(ResponseCode.SUCCESS, allMessages));
    }


    @GetMapping("get-all-users")
    @PreAuthorize("hasAnyRole('TEACHER','STUDENT')")
    public ResponseEntity<APIResponse<List<MessageResponseDto>>> getAllUsers() {
        List<MessageResponseDto> allUsers = messageService.getAllUsers();
        return ResponseEntity.ok(new APIResponse<>(ResponseCode.SUCCESS, allUsers));
    }
    @GetMapping("/suggest-all")
    @PreAuthorize("hasAnyRole('TEACHER','STUDENT')")
    public ResponseEntity<APIResponse<List<UserSuggestionDto>>> suggest() {

        List<UserSuggestionDto> suggestions = messageService.suggestUsers();
        return ResponseEntity.ok(new APIResponse<>(ResponseCode.SUCCESS, suggestions));
    }

//    @PostMapping
//    @PreAuthorize("hasAnyRole('TEACHER','STUDENT')")
//    public ResponseEntity<APIResponse<MessageResponseDto>> send(@RequestBody Message msg) {
//        Message saved = messageService.send(msg);
//        MessageResponseDto dto = new MessageResponseDto();
//        BeanUtils.copyProperties(saved, dto);
//        return ResponseEntity.ok(new APIResponse<>(ResponseCode.SUCCESS, dto));
//    }
    @GetMapping("/get-all-messagezzs/{currentUserId}/{partnerUserId}")
    @PreAuthorize("hasAnyRole('TEACHER','STUDENT')")
    public ResponseEntity<APIResponse<List<MessageResponseDto>>> f(
            @PathVariable Long currentUserId,
            @PathVariable Long partnerUserId) {
        List<Message> msgs = messageService.getAllMessages(currentUserId, partnerUserId);
        List<MessageResponseDto> dtos = msgs.stream().map(m -> {
            MessageResponseDto dto = new MessageResponseDto();
            BeanUtils.copyProperties(m, dto);
            return dto;
        }).collect(Collectors.toList());
        return ResponseEntity.ok(new APIResponse<>(ResponseCode.SUCCESS,  dtos));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER','STUDENT')")
    public ResponseEntity<APIResponse<MessageResponseDto>> update(
            @PathVariable Long id, @RequestBody String content) {
        Message updated = messageService.update(id, content);
        MessageResponseDto dto = new MessageResponseDto();
        BeanUtils.copyProperties(updated, dto);
        return ResponseEntity.ok(new APIResponse<>(ResponseCode.SUCCESS, dto));
    }
    @DeleteMapping("/e/{id}")
    @PreAuthorize("hasAnyRole('TEACHER','STUDENT')")
    public ResponseEntity<APIResponse<String>> deleteh(@PathVariable Long id) {
        messageService.delete(id);
        return ResponseEntity.ok(new APIResponse<>(ResponseCode.SUCCESS,  "OK"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('TEACHER','STUDENT')")
    public ResponseEntity<APIResponse<String>> delete(
            @RequestParam Long currentUserId) {

         messageService.delete(currentUserId);
        return ResponseEntity.ok(new APIResponse<>(ResponseCode.SUCCESS, "OK"));
    }
}

