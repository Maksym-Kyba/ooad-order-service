package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayDeque;
import java.util.Queue;

public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final Queue<MailInfo> pending = new ArrayDeque<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        this.templates = templates;
        this.sender = sender;
    }
    public void addMailInfo(MailInfo info) { pending.add(info); }
    public int size() { return pending.size(); }

    public int sendAll() {
        int sent = 0;
        while (!pending.isEmpty()) {
            sender.send(templates.create(pending.element()));
            pending.remove();
            sent++;
        }
        return sent;
    }
}
