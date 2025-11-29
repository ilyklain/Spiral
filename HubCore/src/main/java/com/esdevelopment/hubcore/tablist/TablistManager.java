package com.esdevelopment.hubcore.tablist;

import com.esdevelopment.hubcore.HubCore;
import com.esdevelopment.hubcore.tablist.extra.TablistSkin;
import com.esdevelopment.hubcore.tablist.listener.TablistListener;
import com.esdevelopment.hubcore.tablist.packet.TablistPacket;
import com.esdevelopment.hubcore.tablist.packet.type.TablistPacketV1_8_R3;
import com.esdevelopment.hubcore.tablist.provider.TablistProvider;
import com.esdevelopment.hubcore.tablist.task.TablistTask;
import com.esdevelopment.hubcore.util.thread.NameThreadFactory;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import lombok.Getter;
import lombok.SneakyThrows;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Getter
public class TablistManager {

    private final Map<UUID, Tablist> tablists;
    private final Map<String, TablistSkin> skins;
    private final Table<Integer, Integer, TablistSkin> defaultSkins;
    private final ScheduledExecutorService executor;

    private final TablistAdapter adapter;

    public TablistManager(HubCore plugin) {
        this.tablists = new ConcurrentHashMap<>();
        this.skins = new ConcurrentHashMap<>();
        this.defaultSkins = HashBasedTable.create();
        this.adapter = new TablistProvider(this);

        this.load();

        this.executor = Executors.newScheduledThreadPool(1, new NameThreadFactory("aHub - BoardThread"));
        this.executor.scheduleAtFixedRate(new TablistTask(this), 0L, 200L, TimeUnit.MILLISECONDS);

        Bukkit.getPluginManager().registerEvents(new TablistListener(plugin, this), plugin);
    }

    public void load() {
        skins.put("DARK_GRAY", new TablistSkin(
                "eyJ0aW1lc3RhbXAiOjE0MTEyNjg3OTI3NjUsInByb2ZpbGVJZCI6IjNmYmVjN2RkMGE1ZjQwYmY5ZDExODg1YTU0NTA3MTEyIiwicHJvZmlsZU5hbWUiOiJsYXN0X3VzZXJuYW1lIiwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzg0N2I1Mjc5OTg0NjUxNTRhZDZjMjM4YTFlM2MyZGQzZTMyOTY1MzUyZTNhNjRmMzZlMTZhOTQwNWFiOCJ9fX0=",
                "u8sG8tlbmiekrfAdQjy4nXIcCfNdnUZzXSx9BE1X5K27NiUvE1dDNIeBBSPdZzQG1kHGijuokuHPdNi/KXHZkQM7OJ4aCu5JiUoOY28uz3wZhW4D+KG3dH4ei5ww2KwvjcqVL7LFKfr/ONU5Hvi7MIIty1eKpoGDYpWj3WjnbN4ye5Zo88I2ZEkP1wBw2eDDN4P3YEDYTumQndcbXFPuRRTntoGdZq3N5EBKfDZxlw4L3pgkcSLU5rWkd5UH4ZUOHAP/VaJ04mpFLsFXzzdU4xNZ5fthCwxwVBNLtHRWO26k/qcVBzvEXtKGFJmxfLGCzXScET/OjUBak/JEkkRG2m+kpmBMgFRNtjyZgQ1w08U6HHnLTiAiio3JswPlW5v56pGWRHQT5XWSkfnrXDalxtSmPnB5LmacpIImKgL8V9wLnWvBzI7SHjlyQbbgd+kUOkLlu7+717ySDEJwsFJekfuR6N/rpcYgNZYrxDwe4w57uDPlwNL6cJPfNUHV7WEbIU1pMgxsxaXe8WSvV87qLsR7H06xocl2C0JFfe2jZR4Zh3k9xzEnfCeFKBgGb4lrOWBu1eDWYgtKV67M2Y+B3W5pjuAjwAxn0waODtEn/3jKPbc/sxbPvljUCw65X+ok0UUN1eOwXV5l2EGzn05t3Yhwq19/GxARg63ISGE8CKw="
        ));

        skins.put("STORE", new TablistSkin(
                "ewogICJ0aW1lc3RhbXAiIDogMTYwMTU5NzczMzkyOSwKICAicHJvZmlsZUlkIiA6ICJkZTE0MGFmM2NmMjM0ZmM0OTJiZTE3M2Y2NjA3MzViYiIsCiAgInByb2ZpbGVOYW1lIiA6ICJTUlRlYW0iLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjhjYzJhZDNmYWEwMmYzMzUwMjc3YjYwM2U0ZWI2MTg1ZWFiZDQ3NDM5ZDJkZmQwZjc2MjRlNjg2MDUzZjZhYSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9",
                "rp4lgczvE1ZOwW1/rhKhtzBvCFz5XolZ7BoEm3bieoDrbjMqvsrjyMDs6KdvxbOQI26JdrdWzJUm5mam47QKDes682dtqVvefD221uDRG9vb6km3Xal2B5sGqdhl9PtuQEeGNZlTI1Ip4kBHBIcugTCWV0NzpG3dTWDi/E7rIKviGRxL4hQXMysY9e8P0de8WOMeQ/X5vV0jkPgc15OLBW+k/VTvPmFGTAv/r0Bp3sRP3L36KB8auDXWpD7DTNgGuJTlDKm1/sjTRO/5+cT/5wK6Q8oxzfrnNgt81syuCwLVpt1SP18zLUdKEGTlsSV/01HLCrQusYyBwu5gxyXkpNnd2+bg4DA+DlgxApssZEYhKKR5UsgQwrcG8GU6O1Gxt73ZSjtkq31Wa2J6+RXYoFnBQC6apIcFHoRGk7FW03x7mZiGauCCNhCIJ6gmCMjml9wwbrFP3lLedIQRn+9NgckvKOtS6dCzwyf/9+A3Fl3GlPqQRhVq96MLDnA28gcYWKToDqgh/Ra0MDJ3alSEBf5MY3ayOz3EUivxQR1ClMu6i3D+aAawqGUc3pbcrNlrlvffBfMAgGc7nTvtWakloqWlE/Xu4CcZ/fK0BIFGf3MD77CRJHF/MfVQFYkkGyuh5zbd/qEmrKaCKvxavopFallTr89zasWbg51nlhA7lgU="
        ));

        skins.put("DISCORD", new TablistSkin(
                "ewogICJ0aW1lc3RhbXAiIDogMTYwNzkxMjY1Nzc4MywKICAicHJvZmlsZUlkIiA6ICI5MWZlMTk2ODdjOTA0NjU2YWExZmMwNTk4NmRkM2ZlNyIsCiAgInByb2ZpbGVOYW1lIiA6ICJoaGphYnJpcyIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS84YzUzN2I0MjMwYjFmMjE2MDU0NTUyODgzYjU1MDQwODg3MDAwNDNmZTgzYmM5ZDY0MjlhMTIyMjUzZjQ3ZjJiIgogICAgfQogIH0KfQ==",
                "as+ENbxPgtwc8Qwy6ek8yFZMsDrHWGhtuB5tfhIUnp0gmr30P3sPErHdLt3srS+mJ5yEv0k2uv5lGHCaynWfi18jkIyp/Q/X8WaN7qiKJpF5MpkHhA48ICkxX90C8dQBxpZ9JZjUXJ+oPuock3oYWpNYdJkDcheQUKGkp19b5G5QXkdb46mtnQlSBU7ZhD/kLUu7KN2jy2+kD5cxzn5Ef2VpRoMi8+WXp3mVq11za8bvg0yvWKyfc2ZiVRvMvVqxi4p6AG5AMbI4EJkYzgt5EW3thqKmg4qAlOCSCli0cmHRuRar0DApd5d73slKf1z7DzVNyG6ak0Y7FcDtkr2vf2j4Iwnxbvh4ksyoh27nJLNSgYXlKgrLOD5VFv4sf97L6LmevTlYRk0wLu+o4Ex1j8E6WJS6vhbYFbCAWpBygHG0KYHq/zq9XetparZFh09d66VpqJd5OdJD+AfTTBpVOTa+guQDkj8p9ReoIolgRz03GJiHqilPYT35jmH7kBNJsfdmGK+2jJnITHjPOF7tNprMyg7a4/Qj/pstR/gNbBq3c6q4/naChGHyEDSo835k8OpCMwUFlNg20bLstsjqJ4Png9RIqlN4AA7hUADm6O5Gz4lnB+mp5m8ZmXrbpBGv2mIEzuvhep/9dWFAJmCtLC+BUW/b/9FUTREqWhw0AXw="
        ));

        skins.put("TWITTER", new TablistSkin(
                "ewogICJ0aW1lc3RhbXAiIDogMTYyOTU5MDIwMzEzOCwKICAicHJvZmlsZUlkIiA6ICI0ZWQ4MjMzNzFhMmU0YmI3YTVlYWJmY2ZmZGE4NDk1NyIsCiAgInByb2ZpbGVOYW1lIiA6ICJGaXJlYnlyZDg4IiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2UxZGMyZGVjOTBmMzc0ZDZlMDc1YWNmYTE4YzBhMmMwZDc5YWE5Mzk1NjdiZmNkY2ZlMTk2YWVlOGNmMzM0NTEiLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ==",
                "u+XgMFGg3/tTtD6O6wabu4cRiCY7Y0YwmGVb/6jmIYZAMUP7xySFKzxZVnORjsmNajxdYkngRcJI/jXVU/3RmTBOHLXzUaq/anoL9uaK5AtOER1vLfyynDSlyilRHccBDjpKrl+dx8noIO/Q5fdU9SHMKPy/uZWl73n/V8Kw+uh+JqPyYqArLCKNedrKiyqveh/x4MIJdJx+tRomROezDoOhUsYdM2IXsIEecVPKldeSqL1swZNzPllrOE44DN2+v8tvs/BWhrGxCagD/Pf9Csdjr+RHqj2CJP3fST67uhb6iMr8ItS0s5ki9MBWIUVqSaTSc+0yD9kSeuLs70eammJzEnOWts1P/559r9XgwG8hqbhO/dvj12SBoZOTLre2dbvBrQyzh/g/GK51UB8FQMUnN5T8usC56uXkhMHBfkBtrXLiwMUdomDNyRbB36eAxoNDKR83RjLUsIp9sqeArxidqAtqaFVFSfsXGa7Hjd+4XAaaItmsejhsjFXBbmta8BW6221UdsrLGkYglFlkL9xCsn6PS236/5YAu9paWsoHD1axMbMCHwqJvbkb3OimqiQ9sHXYZKsukStNv3ijsuuJWtp2mnahaRLF1EewDiS15RlUBm6+J507x6iSt8upqO8AXYwSBQ7BQWVLzF3UI5Weuf3Ptc8Fg9W1ikuAWDo="
        ));

        skins.put("KITSPOTS", new TablistSkin(
                "ewogICJ0aW1lc3RhbXAiIDogMTY5NDQ2Nzg2NDM0NSwKICAicHJvZmlsZUlkIiA6ICI2MTJmZDAxMWY4YTQ0ZGIwOTU3ZTNjM2MyZTBkYmFlZCIsCiAgInByb2ZpbGVOYW1lIiA6ICJDYWxlbnRhZG94MTIiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjcxMWI4ZmY5YmRjZTI3ODAwNWIyZTc2YTJmNGY2NGQxYzdmNjZlOGZlNzQyODlkZDQ3OWFhZDRkNjczODA0YyIKICAgIH0KICB9Cn0=",
                "I+RendHcrh72opRsQ9IpMTlNYj3yT9KmPgmyeLaC9Zfzh1iTYMt+eoHu7888k6HanihE5K3zw4SyVXK8MuYZ26Qxlt1rXbXXwdvZna2pn5aY836+vS4FNIiVCvwllg0F5cMfupzAJtwcy/pgrce+R7RDdB4QJEYePxNJ1LMbbi2db/9zbwC+5QSijyr4SfxJibfGUgnR/GISkxHQZlOC+IyppFkW35Ci9MSnJy+QM+pL492tibCppEKvIC/VEocI8rbOvGcddAKnqt4EFWyKnFsiT9Lt0tDL3CAJYSrOED23rZoSHF3Vjqu9UWv1/AugIECuwClkdpDOulrBfL5X5AIM62Q5ssfKAbKGrD3N+pRv5M/yGJukZXgN+0KqZj5h4P5hkSdOnwbQmIkLEEmn6+iVR+tVywXaKC/E2ewzflqOrdtMjgG0ugkyLisYJT8qHQatTBYRBzyxIRIRkCxyHtZFaHfk0CIq33GO9OJtZ0tVeB8v8z94TJeJr8CFUDz1BOL1/LOCVvk0kORXYae2Lrn7QxnA0UNXrs9pue6ypn4XphrHKWxq+KQOx2XmgSnoUiOKGTbhB8XH+rPGguXYF7fU07SgAxmG+bI12EeybRpksQm5kSGfk7AjfXYAes74y46cJcPc2230lEAf4KkCux1KfBwD2lL3FMMJnpk3Tw0="
        ));

        skins.put("KITSUHC", new TablistSkin(
                "ewogICJ0aW1lc3RhbXAiIDogMTczNzU4Njk3ODIzMiwKICAicHJvZmlsZUlkIiA6ICI3MGQzMzg2YzU5NzA0NmU1YWM4OTNhYmZlYTQ5N2IxMCIsCiAgInByb2ZpbGVOYW1lIiA6ICJST1lMRUU1NDYwIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzI4ZWM2ZjMzMTc3NDZjZDEwOGFlYzgyYTVlMWRiODMwZGMzYmIzNWZlOGQ5MTVkMjA3ZDMwYWJjYjlmNWQ2ZCIKICAgIH0KICB9Cn0=",
                "UWx198S+x4knAkT4dIBDV0VKSRWbjcNpyEvuREkEIVFoA6fHWhhKfT4iRjggNdaZnQN9LYDaX4fsrFJZvkbbUcv2WYM074/HS9m5MTbvTaquwKQAdmsaqh/VUXrHEpmJr3wHGEVZqlu6Q8v7JFoyH1lYJSyoMFMJF15/0PtM3ANkc+l9Rl0hk6RUTdlpRe8sagp6sqLkVDvA9xMivzDc1J1+eSYKnF6Z3mTsGmF+JmOmv3gjUhYD+nvmVCb+L3P/rTmcPT+CTk5PpE4EAhYTJ1cPa/wnxmTjsKW4zRoFm5UdeWyhmv3olYrd7G1X+BHewxLrB2GiNCzXH9jUhJv/x7/BnmnuMbhXv1y4epzbVQHE9EfMjkmQzPLUtDtaXxTCc/zQglsQF6bEkIEy65pcyM/OdPQScmGsMUufdp0en9G34B7H1SKlFgwSi83Q1dkpX6ZZR8o2oxhMue4rP30QIV2TglcN2x2J9aOfiLk9FARblxFQv2yWJUWpBA7pt317go078Kks1abruOJO8SZAxo86u5ieL+Fnnfw29jDZigJnlvjn30+um05JNYmL29OrPKWAHHupEV+QThSyJVsb1+rBvODEGVXE0Evg51Pug4az9wI+zZa5YextLdd5DAznJJWpTBbSDcYgOYd8Z+UqDYMMeo4kEXHLIeORMie+SRY="
        ));

        skins.put("PRACTICE", new TablistSkin(
                "ewogICJ0aW1lc3RhbXAiIDogMTY5NDQ2Njc0NDQ0OCwKICAicHJvZmlsZUlkIiA6ICI2YTE1NjRiMWY5NzM0NWIzOTNlNWU3N2UwMjU1YWZjNiIsCiAgInByb2ZpbGVOYW1lIiA6ICJEYXJrX0h1IiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzUzMzQwYzQ0OGYyNWYwNjQzYzRiYzI4YzIzZjY4ODg2MjNlNTdkZjJjMmI1NTVlOGEyYzI2NTYwNzk4MzVjNzciCiAgICB9CiAgfQp9",
                "eJUD8DOy2oIDOHh0tujtpBgKZXS0AZ1W3Esmongz7mqN8H7c1qjOvAYTrd4YIidqLBhY3+CwDaokeOxdIkXcYPTtqOmUfpJj5rXSeayA2PrbzmwRdCxq6hTb4vth1wphwO4spKmwsyTsI/TkeVVFpAHcl30CSWDZe+/lqjwI9mbrfLNwD3OgrQkCPDuI1Wk7oLGeZpaTBTBeCzU48xgtMqIIkLoqBIz2iq4E7kl0bTm7cL/ArtJ1V1r4aXpC93Tj90tFvyedE1DcCePrC43/Fpccy5B+ym3fydk//Sopy8+jC16G97E7DI9uhtxf7iIXEAN2sU6+/K3f9gaEtxxWrIfpImdn5gsyY1G+OdlKYOCZ6sScvkmUnGN8+/x2qgskzDOmXVb29ThjIOOOQArfw5Ur8dm72Y/4muogDSWG8igGlFiM+QziguEoIYPdySJEC4plLH3j5yB4igU17y/sMHoTk0tmqxMIIPlwN40OCJx2lXJRBFZ91NLvCxk3VlbcCnpmRe34h4kKdDdY0eITBVYk7hSigiDTRAJiv+8/Ggy+a47wIm4p+A249fcXemzPGH/ig0r2TB56FMzI3gq0WLVpX/8w3WEjY4sBkY8jPvHmlIzehAc5ps/R/QVW2RH9rp8hLgHOj9CcLN2SW8grbGp6GFcNnrIcT4XtEAWEwPU="
        ));

        skins.put("HCF", new TablistSkin(
                "ewogICJ0aW1lc3RhbXAiIDogMTY5NDQ2OTgzNjIwNSwKICAicHJvZmlsZUlkIiA6ICJiNzQ4YWExODk3ZGU0Y2RiYjFhNTI1YjVjMjM3ZDc2MiIsCiAgInByb2ZpbGVOYW1lIiA6ICJUaXhpOCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS82NGQ5MTdhM2RiZTZmMjdjODFkOGVjMzc3MDVlNzJkZjIzM2VmOGRiMGNmOGU1ZWY5MjQwNDdlNjkzY2ExMDJkIgogICAgfQogIH0KfQ==",
                "vV4xE7sfRkeBAruwUUsWVPpbsqIgiNF2DmeWVYiueGlXXn3yQgKViTPs3hRHcMtABqmiDlCO12VbllSwufpE0gjMOac4dE+u992CThzl2IDgUbTrEyX5BcZQ31dCrnUrLMoLq4BSSRD/p06rEy3RIzIa3h8uHL57kSEsCJ7AjffRxlJZFRqsj+mvDJlSJkJZMnuk0h4pRUSlenu7fXuqOsmM76Cgpi2sIkIugMhyXhYdIzkkDX1BXWS3pIxBlp51JRzbAkQF7LCc9iMnjCUgXlZkAtPhdkNkvqmpvBnZqUEgPZAP1WHTHN8RPhmlzlJCYoAZcNgWrdDixtchlMLsJst3XFknR/8mQXlug5QMapkn+6blnvI5hr32pV4f61EtNmGgeWZhhyIl7nUQSscgTen0ZdGAliAEESfMji/gcQdXDcw0Gii9WsOv3AvQS/HbIbsQZFolqQpw2C3V5w+cwE5cQ4fooj0WIhfyGnJA9+VhAyS0aFlpAeS38AAz563k3DPfWUM1Ry5Wj2i6TJBBUEeRiVrTbtRY13eVXUkYOcYxT5sWK3Covf/PSvd8LeppQJTJ5H+AJ4W3RZGb+VRpruF10PDJjHhB/ZtxyPoEuy6JP7za+xk/2opkDpZ5A+qsducW8S824khLlS04KB/nYLZ9aVkiRhiZ0d9Vm0ZlNrg="
        ));

        skins.put("UHC", new TablistSkin(
                "ewogICJ0aW1lc3RhbXAiIDogMTc1NTcxMzI5NTYzMCwKICAicHJvZmlsZUlkIiA6ICIxNzRjZmRiNGEzY2I0M2I1YmZjZGU0MjRjM2JiMmM2ZSIsCiAgInByb2ZpbGVOYW1lIiA6ICJtYXJhZWwxOCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9mNWVhZmE3N2ZmYzg5YjFjNGNiOTM5YmVjYTFlMDM2NGExNzZiOGY0NGUxM2JlNzZkNWQ1MWI1OWZkMDg0MTQ0IgogICAgfQogIH0KfQ==",
                "nykUCQ/yKs8bzWbzLc0hio7klUIl2DBqKzbkWV6HzgjVlbfyzqVhZt83y/Eqc0DLqs575cY5L+c8M/exXJMDxsI8VDx5pjSAUU+Dkozw+iSxTewjwcf/f2Gwl4Fq1KWQU+HOoMLKgVA0IlBKwmiM6Y74WpzVmDrUoEE1pAbvfudvJSHInPuwhnxQb+d2MrrteupFpUy8CYkt/mBSOj9Q5YP6SeWmgfcsPhxt+Yg4WwJsBQ3s9CNwgIDOVjvw4+pSwkP7fngFAzfFoldHsA3jLNYAtHSAUKLxdhHrV9ZgtHfmNjbbm8VGE8M9bMPwHB0qiAI/H2QC4gmAQgEhOZYMgzqIC9w42WZitFIFWuwZ+3A28G834/5zfm71QxG5V2d8KQ53GMlLdbo49MW2Gj85HwDLH40/EnQdXjMJBOx0LYetkIu36KN5bh40gzZHmnkrCfP4mv5yByr7oeKms2y/Bylc3c4mmJuAKwqpixLZXQ8+xVXuKBW6OYuDhYrHZRJQeVVATfhGCxJIrABzIrmpl0+7lvplnqSTy8Zuvas8cuLN3UMpC98TPD3D0GEwz1YLo7j1Dllgn7CB2J354UWoA0puRnVIGB2/yWu8OweS7zPzeTL/rWvUre4vrPnFhB9ctVOtXU2Wn5rY/KhDwqORO4kEKq3PViXQzhN+VzykRok="
        ));

        skins.put("QUEUE", new TablistSkin(
                "ewogICJ0aW1lc3RhbXAiIDogMTcwNDAzMzEyOTUyOCwKICAicHJvZmlsZUlkIiA6ICIxZGI3ZjUxYWZmOWM0NTcyOGZmNmU5MjMxMmZhZGZkOSIsCiAgInByb2ZpbGVOYW1lIiA6ICJsdXNtZW4iLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2Y0OGMyMDA3MzYxNTIxMjE3Njk3ZWZkMDBhZjQ1OTFiOTAyNTIxNmVjNDA4ODRlYjQyZTM1ZjkwNzE0YWYzMiIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9",
                "LqAiAXWiRv5WI+PO9MvYv+vZacaqjcKM3diU60jrwbDfOONzRjkWFgc9qbhK1+RCvPhQ/vXFxjxHCy3HZ6rkdYog/qLjUQ+CY+IDCRE77A/KGZsELhH+DaIEVb5aEbCdyY854q7iR4JYsBOhFwE2fF65FIUDcrH6+Mtd1mljzyDKFBVNzGYO97qMk9yNWgId7YRxuw/JOk9KuxrbboxGx8tDfnzHMZnrYmK7Tn9WPqPfSW+w4oZQ3ybV5TZ2Xe73MaHzTZrfzWL5Zghj2D0kH6CvE3F0uHPAYTg9PFGKOiJELMpy0R67+HJcYEP9hmLvqqL2F/JddGGUZhSBfiaKzLFuFutETqTtmWrO+GQvjqhkIXZXTepk+f41ZoUmSPZhSg10msxPbU5wXPnUqMrWHhWZRFjtf8+gumKQjybLi3sPF0uPfOKHnkhZk2CfJrkFDaBlq1ZlDlol/sieqFPaP9c+l3UdYmxFHR4MeNJYMfW3jTKlsTl7juPdRs0WK6GE7g4lDEyqA6N1SSa6iux58eFRIBzlcNI6Z73dcCNJDjd4A+6tM7cAgzUsM3BR2BrWaC8xCu96Mes/obtF4UbK/S1fvfXCRpl6s8XJqBOgUtanuxvoIGRsN6eraIfavMrSEkWbAwaUtN9rOymshvcof1mOY+nAF01LnwRhQidsjvQ="
        ));

        for (int row = 0; row < 20; row++) {
            for (int col = 0; col < 4; col++) {
                defaultSkins.put(col, row, skins.get("DARK_GRAY"));
            }
        }
    }

    public void onDisable() {
        executor.shutdown();
    }

    @SneakyThrows
    public TablistPacket createPacket(Player player) {
        return new TablistPacketV1_8_R3(this, player);
    }
}