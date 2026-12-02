package org.example.constants;

import lombok.extern.slf4j.Slf4j;
import org.example.entity.Button;
import org.example.entity.InlineKeyboard;
import org.example.entity.KeyBoard;
import org.example.configs.Config;
import org.example.configs.ConfigLoader;

import java.util.List;

@Slf4j
public class Const {

    public static final Long ADMIN_CHAT_ID = 105564173L;
    public static final long UPDATE_BOT_DELAY_TIME;
    public static final long CHECK_NEW_REQUEST_TIME_DELAY;
    public static final String ANSWER_FILE_NAME_PREFIX;
    public static final String NEW_REQUEST_FILE_NAME;
    public static final String DB_FILE_NAME;
    public static final String ANSWER_ATTACHMENT_FILE_NAME_PREFIX;
    public static final String BOT_PASSWORD;
    public static final String DB_FILE = "bot_data.db"; //todo delete
    public static final String BOT_URL;
    public static final String BOT_TOKEN;
    public static String MAIL_DEBUG;
    public static String MAIL_IMAP_HOST;
    public static int MAIL_IMAP_PORT;
    public static String MAIL_IMAPS_SSL_ENABLE;
    public static String MAIL_IMAPS_SSL_PROTOCOLS;
    public static long MAIL_IMAP_TIMEOUT;
    public static long MAIL_IMAP_CONNECTION_TIMEOUT;
    public static String MAIL_IMAP_AUTH;
    public static String MAIL_FOLDER_TO_SCAN;
    public static String MAIL_USER_NAME;
    public static String MAIL_PASSWORD;
    public static final String REQ_ADD_ERROR_MESSAGE = "\nОШИБКА ДОБАВЛЕНИЯ ЗАЯВКИ В БАЗУ СМОТРИ ЛОГИ!";
    public static final Button BTN_ALL_REQ_HENDZ = new Button("callback","Хендз","all_requests_hendz");
    public static final Button BTN_ALL_REQ_MKB = new Button("callback","МКБ","all_requests_mkb");
    public static final Button BTN_CLOSE_REQ = new Button("callback","Закрыть заявку","close_request");
    public static final Button BTN_SEND_ALL_ATTACHMENTS = new Button("callback","готово","end_photo");
    public static final Button BTN_CANCEL = new Button("callback" , "Отмена", "cancel_work_with_req");
    public static final Button BTN_ALL_REQ_ALFA = new Button("callback","Альфа","all_requests_pbf");
    public static final Button BTN_ALL_REQ_PFI = new Button("callback","ПФИ","all_requests_pfi");
    public static final Button BTN_BY_PHONE = new Button("callback","Закрыть без выезда","pfi_by_phone");
    public static final Button BTN_PNR = new Button("callback", "ПНР", "p_n_r");
    public static final Button BTN_DEMONTAGE = new Button("callback", "Демонтаж", "pfi_demontage");
    public static final Button BTN_PNR_WORKED = new Button("callback", "успех", "p_n_r_worked");
    public static final Button BTN_PNR_NEED_ANOTHER_DRIVE = new Button("callback", "Нужен повторный выезд", "p_n_r_need_another_drive");
    public static final Button BTN_PNR_NOT_ALLOWED = new Button("callback", "не допущен", "p_n_r_not_allowed");
    public static final List<Button> ALL_REQ = (List.of(BTN_ALL_REQ_ALFA,BTN_ALL_REQ_HENDZ, BTN_ALL_REQ_PFI,BTN_ALL_REQ_MKB));
    public static final InlineKeyboard KEYBOARD_ATTACHMENT_TO_ALL_REQ_PFI = new InlineKeyboard("inline_keyboard", new KeyBoard(List.of(List.of(BTN_CLOSE_REQ, BTN_BY_PHONE),List.of(BTN_PNR, BTN_DEMONTAGE), ALL_REQ)));
    public static final InlineKeyboard KEYBOARD_ALL_REQ = new InlineKeyboard("inline_keyboard", new KeyBoard(List.of(ALL_REQ)));
    public static final Button BTN_PBF_COMMENT = new Button("callback", "Комментарий", "localized");
    public static final InlineKeyboard KEYBOARD_ATTACHMENT_TO_PFI_PNR = new InlineKeyboard("inline_keyboard", new KeyBoard(List.of(List.of(BTN_PNR_WORKED, BTN_PNR_NEED_ANOTHER_DRIVE, BTN_PNR_NOT_ALLOWED))));
    public static final InlineKeyboard KEYBOARD_ATTACHMENT_TO_ALL_REQ_PBF = new InlineKeyboard("inline_keyboard", new KeyBoard(List.of(List.of(BTN_CLOSE_REQ, BTN_PBF_COMMENT),ALL_REQ)));
    public static final InlineKeyboard KEYBOARD_ATTACHMENT_TO_ALL_REQ_MKB = new InlineKeyboard("inline_keyboard", new KeyBoard(List.of(List.of(BTN_CLOSE_REQ),ALL_REQ)));
    public static final InlineKeyboard KEYBOARD_END_PHOTO = new InlineKeyboard("inline_keyboard", new KeyBoard(List.of(List.of(BTN_SEND_ALL_ATTACHMENTS,BTN_CANCEL))));
    public static final InlineKeyboard KEYBOARD_CANCEL = new InlineKeyboard("inline_keyboard", new KeyBoard(List.of(List.of(BTN_CANCEL))));

    static {

        try {
            Config config =  ConfigLoader.load("config.json", Config.class);

            UPDATE_BOT_DELAY_TIME = config.getUpdateDelayTime();
            CHECK_NEW_REQUEST_TIME_DELAY = config.getCheckNewRequestTimeDelay();
            NEW_REQUEST_FILE_NAME = config.getNewRequestFileName();
            ANSWER_FILE_NAME_PREFIX = config.getAnswerFileNamePrefix();
            ANSWER_ATTACHMENT_FILE_NAME_PREFIX = config.getAnswerAttachmentFileNamePrefix();
            DB_FILE_NAME = config.getDbFileName();
            BOT_PASSWORD = config.getBotPassword();
            BOT_URL = config.getBotUrl();
            BOT_TOKEN = config.getBotToken();
            MAIL_DEBUG = config.getMailDebug();
            MAIL_IMAP_HOST = config.getMailImapHost();
            MAIL_IMAP_PORT = config.getMailImapPort();
            MAIL_IMAPS_SSL_ENABLE = config.getMailImapsSslEnable();
            MAIL_IMAPS_SSL_PROTOCOLS = config.getMailImapsSslProtocols();
            MAIL_IMAP_TIMEOUT = config.getMailImapTimeout();
            MAIL_IMAP_CONNECTION_TIMEOUT = config.getMailImapConnectionTimeout();
            MAIL_IMAP_AUTH = config.getMailImapAuth();
            MAIL_FOLDER_TO_SCAN = config.getMailFolderToScan();
            MAIL_USER_NAME = config.getMailUserName();
            MAIL_PASSWORD = config.getMailPassword();



        } catch (Exception e) {
            log.error("Ошибка при инициализации констант: ",e);
            throw new RuntimeException("Ошибка при инициализации констант: " + e.getMessage(), e);
        }
    }
}
