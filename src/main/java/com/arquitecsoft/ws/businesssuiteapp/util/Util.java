/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.arquitecsoft.ws.businesssuiteapp.util;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.io.FileUtils;

import jakarta.servlet.http.HttpServletRequest;
import javax.xml.ws.WebServiceContext;
import javax.xml.ws.handler.MessageContext;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 *
 * @author jesusdp
 */
public class Util {

    static final String TAG = Util.class.getSimpleName();

    private final static String FILE_LOG_LOCATION = "/tmp/";
    private final static String FILE_LOG_NAME = "WSAppBusinessSuite";
    private final static String FILE_LOG_EXTENSION = ".log";
    
    static String SERVER_NAME = "JDBC/bs-mobileapp";
    public static String ENVIRONTMENT_NAME = "SQA";
    public static String COMPANY = "EPA";
    
    static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

    public static void main(String[] args) throws IOException {
        try {
            //getEnvironmentName("wsapp-acg-sqa.arqbs.com");
            //crearImangen("D:/", "iVBORw0KGgoAAAANSUhEUgAAAcAAAAHZCAYAAAAR/OsgAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAAJcEhZcwAADsMAAA7DAcdvqGQAAFOISURBVHhe7Z1NjyXHdabvX9FKgrbTDbPqDxjQwvDKu24ZknkBYyAMIc3AMzA8MMkWCZgDVnk5CwIUMOimRRmmZKlGNOQFMVCzu9UzZpPmV5cELSiSTapJCpyRKYqWY+JERkSeOHkiM/LjfmW+D/GybkZGnDgRmRnvzazbdVdmIP/2b/8GQRAEMT377LPmo48+atWbb75p3n//fVUvv/xy/LlaHZvTuzbu3VNzvFqbH8j+WstXtj3T+gex/Pj0bmuMH6xXZv2Densn8rlWefzArP1cGHNWvT6vfKi5zThbsznwdc6r8Z5VNUyxAZ6fHLFgK/PgD35nfve7Wv/6r/8KQRC0aH372982H3zwQatef/11c+/ePVUvvfRS/Pnk0ZF58g0b940nzdHqQfN92V/fcq83nqzW8ge/b7eVut9/0O9jZbuQy/PB71t/+b550BrYyd3fWTMsNMDE6M7N6fEIA3Tmd3Ri7lpnrgzv++ZP7AT+yfc+Nb/5zW/MJ598Yv7lX/5ler3yV+b3fu+vzCvaPgiCoD3T1atXG6YmRXd3b731lqrbt2/Hnw+sHjBPvEJxXzFPPLAyDzzxiugvV/6c+Ypdn5vltV554gG/v6r7lef8vleesP1+xTxHr5/7ilk98MT21t/nnvDjJYWx/bP1mO9av6E3A59FM6zuBomMAdLd3/GptT6LM71Qh8yQ7oKrBkUGeGLfiZycV+ZHzvzpp5+aX//61+ZXv/qVuX//vrtlf++996bXjUfNhQuPmhvaPgiCoD3TU089Zc7Pz1v14osvurtATS+88EL8eeniRfPojRD7qrlkjSo8gbt0taPcrp0XWfnq0lXz3tVL9fbqkrnqc07rsj6p/sVtrr/pWChn8pb79//G/PHq98xfvfxr6z3fswZo/cjdDWqPRAOV0bk4x2uzDneADmrj9/mSVo7s3R+1pQ7JBMkAv/c//hiCIAiCtibyHvKgyvzGU2yA4fHnZ5995u7+KJn3XvuvEARB0Mz04h/+4c6k5UMizyHvIQ+aygR7GyA5MD36hAFCEATNU5oxbUtaPiTyHPKe3/72t9s1QPc7wLuVAdKHXuj3fjBACIKgeUozpm1Jy4dEnkOfoiUP2qoBhk+Bvmk7pU98vv/+NRggBEHQTKUZ07ak5UMiz6EPxZAHbdUAibvi3wHCACEIguYpzZi2JS0fkvOc995z/0yC/jXCVg2QOqNOqXNKAgYIQRA0T2nGtC1p+ZBggBAEQdDGpRnTtqTlQ4IBQhAEQRuXZkxtCpSWt0nLhwQDhCAIgjYuzZi6FMhtl0rLh3SwBvh3f/oF84UvcB2Zv/6RXndqVX3/vvk7ZV+pbj92ZL7wp19V95Vqihhd2uU8b0I0nj947CF13xiNPRZunjd8LOeu1uvyW78//bnbI2Y4vs3riUkcf3dOJXXqsTXjtORBeX7pj8xt+1qeZ73ijJRmTCWSaHW6pOVDIs+5eOl/mSd+foAGyBey6mQ5nMX5kAxwI/PMLkp1/4YkxzOVxh4LuTB1akfz19C+5NGmH/2R+YPJc3zI/PWXCg2D5kg5tvljHmILM7dxHvpW9br8uqxi8Xa8z/I446UZU6kC2r4SafmQDvoOMF3IqgO9icVtE5rCvKaI0aWNzTMMMJFcmDoFAyzXjx6aPL/qeFtD6jQLul70Orlj7mJ3zGnxdUnmL+8cWZ/FcSaQZkwlkmh1uqTlQ9qZAdIXOL7xxhvmtddeM3fu3DHXr1+f0ACr1w9966v2BE3fSbmTi9/yixMwxE3qiZOx2beM2zzh3YnH4v2du4BY3+5ETevIC6AzhlVrHrRYyX2u3/xFvIl5TsYh9nUdH61OeHer7ZPtu49ds42m0cdCyMWL7cO8Vj9l+/L5431qx6q9n66YbXkEpeOq5OKx87tfzrZcO49tOfXV79iWjb+haCqUV0d9ylWZF5I2N++5mJQTL2uqOdZqDOr4WR+yz7Y4Wn7y2PWRZkxdCuS2S6XlQyLPuRQfgf4/c/rwT8xqfdtp/U/U04dmvX7VnP7TO+bYlx+ffeJycLxbl4c2xQa4iTvA6sTxB/FLv5+cnNXFUC/SoV7jBLEnYB1br8P7bpwU7gKt+3ExG/vTmLcf47lm8uqM0ZKHNLpv/VH1eqABjp1nl5u4kEraNerY/P/aLxYl7dVj15Wr0OhjocjFjO19DmJxb8TT5i/bZxUzPVbd/XSOQ8kjUWN/1WdY4HvnnDuP7ev+x7Z7/E3x/LsNkHJIr59a6TH3kvObkRyrnNdKzfxkn61xOo5dX2nG1KZAaXmbtHxIiQH+73OzeuoDHz1ABmjN7eF3qu8BdIZnDfHdel9llBa/bycG6A6svHCSA5s5WeO7uWpbniB1nfQiqWNrcbsvErUfruTkK4nRkYcYZ6nSsfo+J5jn5sVV0o7q5C7Asn67j51V61zpbXodi1hWK22vzOug+eN9aseqq5+CcTTykBIxesXvyi9V/2PbLz6p+zinovplx9yL5rOl/6B0rD6WbKccG9lne5y2Y9dfmjFtS1o+pMQAf/GWNbCfpHd44Q7QGV7F2VPe9Jzh/Sx+EzxB+7ZmgNUjC6/kQIuLlJQ9sdKDLE+IzjoursjFy/WfOWncu1Nx8lfvWFmMMKaSGF15+Dmpt8u0qXluXJwl7bJ12vZ1HbuCXLkmORZNuXmO54Myr67frvlr9kfixz/tv6OfknHIPBTxOR9yzmo513Vq9T+2BfPM1Rhry3niRPHz+9Nj7pXNO5Vry+dMOQbJfLAy3mdXHB5DW7P6SDOmbUnLh5QYoP8d4PmZvYuLd3bSAD8xpw/viQHKg1tLObGLLohc3CGLqFdmf3oyUXxx8vGLrSRGVx5B7gKnk72grtWm5jkZX9juatc2xsJ+y46dyJUr02bQsWCivOrzoWBhpj6K5i9IidnVT8k4ZB6aYh3R36CcvZTzuP+xLZjnqKpuYhZcGWOgnNT8/b5Gu2z/qZKxqqJxNscv++yMkzt2A6QZ07ak5UPSDJAgE6zuBKvHnPGuMDE97RHoz/bUAHMnlitPL6LGSSkupqTvrhM2sz/pR+RAcgtqWFiKY3RfOJWq+Wm/gCptap7rC4vv72jXNsbCfouOnWjT3NdsM/xYVEral8xr6fxFaQtYRz8l45B5qPKm8y2Kx+Z1UM5c1f5wPPsf24J5blXLGyWvtusnPeZBVU7N8lRtcUm5uzXZZ1ec7LEbIM2YtiUtH1JigPQ7wHX4EAw3uVfN+qnqrrC+M/Q406vKV/5OcT8N0Mod/OQgphdQXYe3pROgWafZRsT903pRcPv5IuEMlZ2I8qJz22mbzhihTi4PW78eE5ufjgtejjXV8Hmu8k8vqJJ2jTo2//AhmNL2ncdO5irk2ow5Fopc/di+yiGZV3mcSucv9qnELOincxxKHpoozh98qfmBkN45585ju+366HVslfgd10OqbgN088POCy6Xn7qvWnMabyzY2OVYUynj8pJ9tsep5OrIY8fnKfeaxSBpxrQtyVyCnOdY7yEP4neANc3fAXaxtwZIcu+M6OTykjGquF917WM9cZJqfVNZPm6VD48n36EledGJTxdOcgF0xyBl83AnZq48fxFvap6T8eTmQW0nx5jm3tVeG09Jn6lGHgtFrm5sr8xr4zjp85fvUztWJf10jUPPoyFnlPp51ivn3Hns48g5bj+2ZePPq8AAW+qkx1yKzWsQWw+0sUbRGKR5esk+W+MEaceOz1PuNY9hpRnTtiRzCTpYA9yUik4ICIKgUrXcBW5CWMPKBQMUwskDQdDUkndem1PJXSkU1G2A/YEBQhAEQXsvGCAEQRC0SMEAIQiCoEUKBghBEAQtUjBACIIgaJGCAUIQBEGLFAwQgiAIWqRqA3zHPPjgK+b0nT01wOtn/x6CIAiCekvzFNJBGeCvfvUrCIIgCCoWDBCCIAhapLoMcHVytzbA//N2/HaH5Itxk2990L4pgsqqbRggBEEQtBcqvwO8ZVYPv23OyaD+6WcNo4t/D9TuU78r0G/DACEIgqC9ULkB8kegzPSSuz+vpz5M6ziqbRggBEEQtBeaxgDD3SAHBghBEATtsUYboHstfifogAFCEARBe6wuA0w+BKMaoEU+Bt2nR6Df+c53ZidtnBAEQVA/ld0B7vlfgukywDkBA4QgCJpGMMADAwYIQRA0jfbWAN944w3z2muvmTt37pjr16/DAD0wQAiCoGm0lwZI4A5QBwYIQRA0jWCA+8L5iTk6Oqn+0kALMEAIgqBpBAO0nJ8cmdVqFXV00mVDGwAGCEEQtFUt3gCd+SXGc25O1t1GNDkwQAiCoK1q8Qa4Xh2Z7A0fmVK8M/T1vFGdrOs7xnX4Ozid9dfuT+akd5xpPRggBEHQdrR4A8ybzpk1x8qwHMGgvMlF0ztb+zvIwvoSak87YYAQBEFbFQwwms65OTnyd2XMuOo7NZI1OGlUwug66xOybmgv6ynAACEIgqbR4g2w8QiUG5pmSLJ8SH3eZ1d7AQwQgiBoGi3eABsfgolGRI80lUeXmqENqh82ff+yXgYYIARB0DRavAES2X8GQabEylWj4tsl9S1n7AM0R+t1tV+ppwEDhCAImkYwwAMDBghBEDSNYIAHBgwQgiBoGsEADwwYIARB0DSCAR4YMEAIgqBpBAM8MGCAEARB0wgGeGDAACEIgqYRDPDAoPFAEARB3dI8gQsGCAAAYHbAAK1ggAAAsDxggFYwQAAAWB4wQCsYIAAALA8YoBUMEAAAlgcM0AoGCAAAywMGaAUDBACA5QEDtIIBAgDA8oABWsEAAQBgecAArWCAAACwPGCAVjBAAABYHjBAKxggAAAsDxigFQwQAACWBwzQCgYIAADLAwZotXcGeH5ijo5OzLnfbKVP3X1nV2M5W5vVauW0PvNlO+XMrPcmF5DFnTdH5mQWF19PZrLuHK4B0gHwi1bQLgwwzWFtl64JgAFuETIbv4jton+lz7N1T/OjGPwcTLYnPC/7spPj2cKk+ZybkyNhfjz+vox9ijy0GPsyvpEctgHaA/DGju8Ak5OA3hFOcVL0OblmciI6djEW6nNXBjElfO7kPE51Xh46mz6/dnH+drGpnPZxrAOYwgD/4R/+wfz4xz82t27dMj/5yU/M7du3R+lwDdDdTfh34Lycb9Pr+M6cvYNMyq266gd87BN71xDahruH85OjWJa2rR6xJfW1fpLYmkmkcVzOvk3sim9rfXBY3XzunK5x+Jx93OYcifxJaq6+nOXnCNtJ/KrP4rk/YTGTPrtyF/Dc+GsH9dk8fkmOag76vOfG1ognc4pt0v3q2Ibmwfsk4jbdsYW6K3NElZM++HyvzdrXXZ/V7UJu+vhF/PWa5dE8T/O5t/ed5pyOuTmPXWMumFcag4+fVGVl+nwcBrgDtJrKAN2JoJ0wcVssREm5OMlb6zOojLfNvdunclepuihifUemHxk7QcThbXj/cbtwLLKMiLlzcuOoy9zxoA2Km5sj3meSa4+x0c/sPFna5j7TZ1HuHJ4bf+02/Xnptx0ubn08zuyCfeZy6DhGkjA2LV5s3zKf6thG5sHr8u1kX9t8+0WcYvLXWg6hX0LtSztPBTz31r4z8+LaZc4RnlPJvLpYuePI0MoIPh8HwGEboD3o9TuPPfgdoHrSWcK2krN759m3vq/myLUNr3nbEJPXJ3L9aHUjLRcjb8PLtT58NQdvK+vLPGQ/hCxzMVrmN/c6V7+0nKAymX+unrbPte/IncPLXVvRt6vEqQwgOQayndwfUONn4tE+nhtRUs7jy7gBWa8tZttrwsUS8932Wvar1aHXvIyjxdDa89eyjZPImWiLo7WnfZGW4+g3HW1xZd09BneAVlPdAUbkCRO2ZXmgb31OW1v+OKItplZG5ModAwwwG8vD62q5+01HSZmL03OBoNf8HTQRynNxtPK+c6/G6Midw8tzdVTYglfSjuq0Hhsl3tj51KA6JXPMt3OvCdqWc6C9dvUy48/VD2WBXAytfW4/R5Z3xaHXnXScF6GMfraeD/sNDNBqIwZIJ07cDI+gqpOq+YSAyuuTqLs+Q55wYVuU1zG7Hx1GZOyElkegvcbO6Myd0/MRKG/Pt9XX6fGI5fRTGxuPQYjt1rlP+uyZO4eX5+pwbJ11PUCbF423xzGKm/UcNOKdhbot88nzjNvj8tDPP7fB9hXMt/aal7niTPxYr+2Yh02WO4/VeJ2ZFxGv0TYzZhVbP38cGaEP0XcyHwcADNBqcgO0uBPBnmyk5Bfi7oSsypPHBfQuuU/9gDgB+TZ9nL4kprsgtH5kbInWxhX3HHuA9ZfNnSPiNcchFyMP3869ZsfDyZerY5PxLcVzX/ghmBhb6avRTqvToFoMQx7uAxJEEstKiaOPTYnH89DmU+bJtwfnQU0z558ltGn/EAzLQXnddm7G+G3H3HakxijoW8bqnEdLfsy+va9X0XEcA6ysbT72ncM2QHagSLswQODRLpK5QIt369tm0AvMJ9gTDtcALdQZdbrLO0DgmZkB8ne18e4ADAbzCfYRGKAVDBAAAJYHDNAKBggAAMsDBmi1dQOc8+/LiNz45j5ugn3YY+9+zdU1/32PzzaO5xLOmS6mPm5tuPOXfWJ35sAArWCAI+BjCa9z4zukcQ/KlT5BN+HiMfV8TX18SupTnfi7vwFvDPrmNAVT9Dll3l2xJusr/HMYv7kAYIBWMMARaGPJje+Qxj0kV2qzzx/w6BpT3zGX1Jd13Bz1MMG+OU3BLvpsoyuffcv3gIABWo0xQDrx+B9BDhd49W5X/OPfWG6lnbCZtvzfNant3J1HaOcXlyQW/zdOLX9sV+yP5W4XyyHmVrcnpf+eicfx9V25zz/JL/eus8+4Cv9gdGzbNr9iXLaiPn5OmqsTP1Zh7K25ivGO+EPZar4ih2ZcK1+eHW+mfhbeVyDbvzKv2bq5Nxpjzxn9nObXeNvcxnq98xYkbazUWLxv5XojsvULxrQAYIBWowzQnjDpAsZOcH+iNf6CQyznZNq6E7gur/5oMae6YOsciLQ/d3LThovlT27+rJ9ex77Yye/qyP4sVF4Hr8eS5FzHcf2Hclc3N0+cvuNidcN4/GZFz/lVc/Lw8XN4G9k+6U/LVRlvjDFm3JaQL89BiVv3J4jjLazPUeuEY5E5Jn7Tkck1zkHCROcMz0PWk/C5VeemJG9J2iaNlTuHleuttX7BmBbAwRrgI4+fOv3lN580f/HIE+bP/vzRnd0BxgvWn1j1OymSPQHDieer1Sc0I9fWncThtUIuViMvkYf2WrZzffsLy8VgufWJ49qy/t02i+UkxidjEF1xfXG2rdpnZn7VvlhbGZ/gbbT2tF1aTrS16Rq3qyPyDfvlT9fYUtreVbbIbQ21jl+YZR9OmeOg9d11zIhcO608bOdeB1wMljPtz8XTymXekrZYvF+nzFhCeUl9QtaV+2fKQRvgvjwCbZyofjMiy3MnYOtJV7hQE1p/8sTXXst2rk9rgPS3APmdYd84tM37l/s1tDpdcX1xUdsGYn55fddPZvwc2YbXCdul5URbm7Zxu/1Kvrmfvlpxe18cy/2milYnF08jV5e2w7EKaPFy7bTysJ17Tbj2PeZGbS/ylpTGCuT66FW/4PyeITBAq8kM0C+izacH3kh8xfoRBSfT1p6MzT9a7DcdPR/7hH611/LED4+FRHmSP+0LF3QmTrP/3DxxBo6LkNuOnvNLMeS46LXb1I6fhdfj7d2mbyNi1W2U8cZ9Pcctyht9J3GV8zLXPle/2kjGGxGx0uOQOSacJFdlDhImOmf4WNrquU19zup6bXlX+bq/t5lAbbR5zsyXlpOrVFZfbc/3zxgYoNV0Bmihk8medI1HCWQmviz7B2PVttVJHNs2LhaLaOdO+KRMuZi11yIOv9ts+4O38Y/thnIZJ9enVocj6hSNi5DbAbXP/PzGcdmytvFHRL9uIZFt2nIV+Y35Q9lqvmE/b5c5L7PjzZ3HLr/6fIm48jpW4wMWcn+IF+C5JnWVvggRb+g50zinfTnROre+ThJP69+RGl1C6zzX/bv50spcEEuuPq9jKTq/ZwgM0GqMAc4K5cIAAGwIMrnG7RnYJjBAKxigBwYIwNagJwTwv90CA7SCAQIAwPKAAVrBAAEAYHnAAK0OxgAP8RHlmJwPabxT5rqNcU/Zh/vAhv8wx6HNgwb7AMp+PKLMfJoTjAYGaHWQBrirxaEvY/IsbdtVb+z+EqaIEZgyVo7J+mD/dMRtHtg8NGCfzNxF/0qf9AnNXuZHMbyBu0+dJtu+zFddOjBAKxjgBhmT57bGOEU/U+a6jXFvqo9DmwcJ9TkHg+BzJ+eR7nC3Pa97CgzQapwBpv+OzL1TcxeReLflT8LOP1xMJ6Y8YcN2LK/+AW1ok/1jzUmf2kU9PveEpG37u2g132pH+m41jrvrj3jX89PIk+XQmGs5l/7fQBX9oWAt10a5NofKsSiKxfoOaHFzbXJ9JIhzgv9bRML3R9tt51wjbian5vFgdPXVYOz5nLZ3CjklcXw5y88RtpP4HedQ23wnfXblLuC58dcO6lM5BxcIDNBqjAH2+ssT/GQN78JceX0yuj/GLE/YsM3LZR1O+PdFLnbmArEtR+fuNyvERaXlnCPkK/pPYoRFg+ry17wPV0/JM9kv5ppehP3hdXbOLF25ivLsHCa0xVLm1G86GnFzbXJ9cJRzQtZT21nCvKj7MznRT+14BLr6SpjofOZ9xteZuZP58fLkmAhi/m3zPSB3Ds+Nv3abNpbWZoHAAK3GGGByARDiZKtOWHtha+VuuzrRk7uCXF1ertVxcbxkfYm2T43ZljvD1WX9OyltA7I+1cn1w8u111o9olGuzDXB28kYBJUNyZVwbVvmgWiLxft1asmdyLXJ9eE3HSVlfJte836oPBeD13OicWSOR6CrL1fJk+uXl7kYHXOhvc7VLy0nqEzmn6un7XPtC48jwctdW9G3qwRggFa7NcAAWwxydXm5fM0fq2j1Jdo+WebiFl50WhmRq1uSr1auvdbqEblyufDy/VqMobkSrr0yh5zSWBq5tn4zUlKvpCxs08/Sc04rS+h4Y5Lry286SspcnI7zWXst77JCeS6OVt53rtQYhdciwctzdQAMkDTGAHs9dtFOXPuz8ceY3bcv1ItBfGQhT+pQR8RW6zfo+ciIx1Hjpm0jWt1cvi5GvVBkxy1fy5+0j1D29/3D13K7M9fSOUwoi6XSiJtrk+uDk3kk13UutpRXZHKydVv/0HuIlevLb1dMdD6rr9O5i+X0s2BukphuM+SfmW+3b0DuHF6eqwNggKQxBuhOLnuihscL7oRNyroW1upED+3DH2N2J3woC3+cVsSIf7DXtin6A72SJM8huQtEvPyCWOdOSv74Lr3bluU8hvZa/qR9RKNcn2siziXPxdMrVyqn/nx5dg4lRbGsZAwtbq5Nrg+OaFutucq5aKv2OufUnPLHw8FiZY8BR8k9LSs4n3Ov2dw5+fKS65TI5k91fTlpzB9Aj8h2Wh3ggAFajTJAAMCyIDN07goOHRigFQwQANAGv4OLd2Pg4IEBWsEAAQBgecAArWCAAACwPGCAVrM1QPzyGwAAssAArQ7GAPsaGgwQAACywACtcAcIAADLY/sGSP/059icaovy+ak5tvsOygD5vwNK/yBw/cebSfHfJFlDyv/hYv5vffLtqy6UfokknlVXfQAAWCh7ZYCew70DDP8+yJkQMxn3j2j9P0i1BlT/E6LqHwKHbWdSXe21O7r475LSeC5Oa30AAFguMECrUQboTS2542oYDw3aGhr9iTNeLuu5WJrRKe1L+uXbWn1XCQAAlsmkBvjmk+aYrbH6PYY3wDN63FnVO45uWO07KAMs+yO3Exugq1fQLy/X6vtNAABYItMZ4HPmQWd6/g7Q/z6veadHa7k1vuPTav1N6h2iATIjcY8wNSOiR45auZ+M8E4heQTa1l7sj/0Go/Q7cvnU9d1GZbpuDwAALIfJDPCfn7Dr6IPmjD0Cpb8e1LwLrEyOG2Nd7wANUP0jt85U6vL0wy21ETmSuqxeR/vsH9d1vy9slmfru75ggACA5bF7Azw3p8cHbIAqmtH1YWx7AAAAnUxmgOojUO3GgkyO/d4vqQcDrIABAgDAxpnOAOWHYLTf/xGVya3X1uh83foucS4GCAAAYO+Z1ACtF5EnjQUGCAAAYOPAAK1ggAAAsDxggFYwQAAAWB4wQCsYIAAALA8YoBUMEAAAlgcM0AoGCAAAywMGaAUDBACA5QEDtIIBAgDA8oABWsEAAQBgecAArbZpgC+9/Iq5+jffMVce/2/mof/0X9xP2qZyAAAA2wMGaLUNA/z44/9rnvveD8x/+I//2Vy/ccvce+9985nNnX7SNpXTfqrXC/pjquG7pZbATsZb/QHb5l92nxnum0Ryf8MQgPkBA7TahgGSuf3P539kfvPpp4amSIrKaT/V0zg/rf94Kin5a+I5Q5ijOYYxbWpsSlz9a01aoBjxWK3NWbLty3zVUUw6B/S1LML8ePxJ+xrBvuQBZgEM0GrTBkiPN+kOL2d+QbSf6snHoc78kouefaVG24Iwx8XiUMbE85Q5053WFGPY9Fzs41wfyvEHBwEM0GrTBki/46PHnNLwNFE9qs9Jv0DRExYC93Nt1sfh7iLUrb5oMdx1RLP027Gej3PKvjA33u101hd3Mn5fTDVst/SR3tkq4ySSPKxYzDS2zyepz2NWbxxCnCoHUXbq49KuJA6LnRlLQshPvnZQn827QHUuZNu43XV8eb71+bE+q9u1HwMRf71meTTnMZ97e99pzumYm3NceE4DUAgM0GrTBkgfdKHf9Umz00T1qD4nXTwDfhF1C0B94Sd3i34hqXaJRTfs8wtIXJDi3UlhfU7Sn6WzDwGVNwJXi20s5jHVfDJ52/9o8UzDK2Wxftqvm1fakP3lxhLjiNdukx2jHGEuRNt83LZ8/flBMflrLQd+DNS+tHkU8Nxb+y48x3iuPKdce78JQBcwQKtNGyB92pM+8CLNThPVo/oc/aL2F7+86N3i4RcFvs+V1++eK2Xa03ZpfU5bLK08vOZ9yNhdMbX9PJ5TJu+2MjVuy3z5zQgvd21ZPlp9QqvX1l/uNeFiiXzbXst+tTr0mpdxtBhae/5atnHqmGP5WmtP+wAoAAZote93gN2PQMViERYBuVjwegGtvRY3kCsnSmPxcj42WY9oa8t/+t1qDEIrbyvT4o4xQK0Ox8VX5kK2zcXV6pUYoKuXOQa5+qEskIuhtc/t58jyrjj0GoABwACtNm2AY38H2HxkVj3u0j4EEx99VRvVIug20kdkEbmIxO3C+pykP9r0eef6EOX6o0HKo15cGzFl7FzetsZkj0B5f43+Pbw8V4cj6iTj1Oa02sgeXzVf7TUvc8WZ+LFe25yFTZY7j9V4XXiOybZd5zQAhcAArTZtgGM/BUq4RcVe7EHxoncLAnsExBcOC32En8qbHxjwdTsXm476Ap5n/OBESx8hv6R+VavG/f4oE1PLh8p8faewX5S7OZRlhR+Cif3JbUK20+oo5OZCndOqScvxVfLNvG47BjE+L0/6qeZRjVHQt4zVeU5a8mP27X09ALqAAVpt2gCJsf8OEAAAwLTAAK22YYAb+0swAAAABgEDtNqGAQbo8Sb9jo8+6IK/BQoAALsDBmi1TQMEAACwH8AArWCAAACwPGCAVjBAAABYHjBAKxggAAAsDxigFQwQAACWBwzQCgYIAADLAwZoBQMEAIDlAQO0ggECAMDygAFabdMA79y5Y5555hnz2GOPmW984xvuJ21TOQAAgO0BA7TahgF+/PHH5rvf/a75+te/bl588UWXL+VOP2mbymk/1ds68o8PL4GdjBnfXgDAPgEDtNqGAZK5/fCHPzSffvqpL0mhctpP9SSNhXrqxXtsvKHtx/Q7Vc5j4+RQ4tK3GPQyP4oRv+nAf6tE3PZlvioAoD8wQKtNGyA93qQ7vGB+zz77rPnyl79svvjFL7qftE3QfqonH4c2FuipF+1NmcAmGZvzoYyZ5ylzpq+JOrTjBsAeAQO02rQB0u/46DEnQWb3+c9/3nzuc5+Lou1gglSP6nMaCzVbCJPvCdTKwpfJ+jan7rvUxJ1DLh7/lm9Go0+5SMf2yn4ibGfbaTlXqu6gqi9lDWXN74XT827NLemLfZeeGrN6lBniVDmJssLvFWyOTRDyk68d1CfPNTNuAIAKDNBq0wZIH3Sh/Ai64+PmF0TlBNWj+px00bOEhdAterWZna2FsRF0l0Arq6tbsMhyQluO1mdsL37HFcpl/EY5W8gJvp/H43c8ScxMe79Z0ZGb7Csbc8Jvls+NjRPjiNdu08bi+2CAAPQCBmg1xgB/9rOfdYo+7Ul5EvTYUzNAKieoHtXn8EXPIRZX9Y7OlXtRXbF4JvB9WltXKaD0GdrLPkrL6SfvM8TPtdNea+1pXyAXS/70u7MxZT2irUyN2zE2Di93bVk+Wv0CtHMUguaiPsAArcYaYBcbuwP0m4kpuUWS3QmEuo02DF5Ha+s3U0SfVE/exfC4beVyfyDXru11jlws+dPvzsbUytvKtLhjDFCrAwBwwACVJEm7NMCxvwNci0db/DHaunYrc3ps652li2R8TNa2eIZ9ok7yiC3Q2ieZYsZ8adGPxTKnykyTR4iEyCfZTmJm2iekuTVykH1lY074CJT31+jfw8tzdQjaJ84TAJYGDFBJkrRLAxz7KdBqcdMefVWLayh3HwahUvbBiuP1ulo0uxZPv09tW9XyKH3y2HQXyPaHXN3CH9poOWljlDmL7ZBr80Mwvr2vF2G5NXKQfRG5mKLcmZssK/wQTOxPbhOynVYn4OrCAMGygQEqSZJ2aYDEmH8HeLCQ4aS3SgAAsDFggEqSpF0b4F7/JZgJ4XeQ8W4HAAC2AAxQSZK0awMM0ONN+h0ffdAFfwsUAACmAwaoJEnaFwMEAACwGWCASpIkGCAAAMwbGKCSJAkGCAAA8wYGqCRJggECAMC8gQEqSZJggAAAMG9ggEqSJBggAADMGxigkiQJBggAAPMGBqgkSYIBArA7nv3bv4cWpl0AA1SSJMEAAdgdu1oQwW6AAQ4HBgjAzIABLgsY4HBggADMDBjgsoABDgcGCMDMgAEuCxjgcGCAWyH3ha8ATA8McFnAAIczewM8il8XVCma0PmJOTo60b/wdAxKXPraol7mRzFizvTlrHzbl/mqAEj6LYj2zRn74l/+ZcpRdPImXxjsvxh5MtIcHPwLlSf/5uH0i6ZX8cuNeflE11h23nJ95XLLAwMczvwNkJuRN5KDuBPjRipNlRaHTZg3mAWlC2I0u9w331vozZtbtO05V183tEhP8434ag7O/Db5Jo/yb8bnb1RdXlMsFJl5y/el59YGDHA4yzJAIpiJ+HnivlzWn3hUFt+BHZmT+spM3p1V56woO2FmlcRhsWN/vo12tof85GsHu0hcHzxHsHR6LYh0h5IzQHf3oi3G5+b0eBoDdIgcztYTxlbRTEaUtc3LYMK8tfWl5dYODHA4yzPAcIIFU3EGwk1InpzBfM7NyZE0K6Us1qc49b7zkyP/KEn0l7ubi3HEa7dpY/F9MEDAmMoA492fZGpzaBhA/eYw+wZxFGkf1RjFdd/YnoA4zra+tNzagQEOBwYozCUYVDgBK7H6vpqjrUyNq8TRYhC83LVl+Wj1AfBMYoBUnizSAbp+Jr5Daxgg6zebx1SE8Yh+ZR6j4fNW2hdvkwcGaHHniTJXdIPR8mYNj0ClAcntgFbeVqbFpZNcK5cxCF6eqwOAwhQGqN/9lS3IvWkzQFs66ePWBiWPJcci5620r7KxwwBz2HnuOIYLM0A68fwjlWAqDXNhdRImfATK+8uZGy/P1SFoHx6BAsZoA6QyeUfiygqNSGvfhsghMd8+sUrr8g+msDaDPwTT1q/b15y3bF+Z3NqAAWY4p19ctTN/AwyPDZ2YUQRT0czFmQprx42IlbsTVZYVfggm9ie3CdlOqxNwdWGAoKZ0QYyfwPSqFl6662je/cm6pOzvp0qNyNKWQ1VWaLpEab+unuyTqN60VuVl+Tta+s3PW6avbG55lmeA/2yetDce6RzRfLJzpfUY23qn/p/Z+NJWDtkAAVgau1oQwW5YlgHeME88sDJHT74p7gC5AVZvLqLpOTNM94U7bhggADMDBrgsFmWAN66YB1ZfNd9vPAJlBqjckdePnLlRwgABmB0wwGUBAyRggAAACwxwWSzKAAc/Ag2GCAMEYNbAAJfFsgyQPgTznHmQfo/npd3ZpR+CYeUwQADmDS2I0LK0C3ZngPhLMAAAAHYIDFBJkgQDBACAeQMDVJIkwQABAGDewACVJEkwQAAAmDcwQCVJEgwQAADmDQxQSZIEAwQAgHkDA1SSJMEAAdgd2sfkoXlrF8AAlSRJMEAAdseuFkSwG2CAw4EBAjAzYIDLAgY4HBggADMDBrgsYIDDgQECMDNggMsCBjgcGGDgjL4heI++Wb3tW+DHMHXcTeUJBgMDXBYwwOHM3gCP6K+Bx+/FqKDvhloli/a5OTnaI/MjYIBgIEULYvLX8lfmOP65/OqrZEJ5/Zf0c+U9WVq/WXj89Lvr+gIDHM78DfBobdbc3NyCfbT/izYMEAykaEE8s9dFXHVpMeYLv7Yg58p7srR+M9Rf0ErefNx4k94HGOBwFmCAJ+bsxBqed0B34p3Ui/a53Ve/y6uNMimPCzxdFKFudQKr7b0pnNCdpr+Icv0kULtYxyr0m5TrbRv5SmMK2+4nvSkQ8fx+nnO236TcKskzMzawNfoviOfm9HgXhrC0fgMiNt2dHp/W12pPYIDDWYQBnocTzi/yDXMI0O8BK1ezC3l9gp6t6TU9JmXfMqyRtG+pG+olUI6sTcxRXixK7lq+sl7YdnVrk3LGGct5zrl+c3n61zDAndN7QUwW4Or4hjc3uUeFdfkIltZvhGKza6ux3Q8Y4HAWYoD2FHN3Nn7hbiza9Yle3c2Ek18zAIHWXqur9sOQbcK2bOckL5aCfHk8WU7t1HKlX60e3wY7p9+CSOdOuBuS5Pa1tSllaf1yKB6/huV2P2CAw1mMAcaFPrymclcmHu0lizmdmJmFn8i1l3Vz9fymQ2ujxWqlJd9cPNpuq+83I6X1wM4oXxC7Fnb+qJCTKy9laf1KKA9meHgEGgUDbGGUAXLCoi0Wb/44cF27lf+EqPIItKV90m+unt+uoIuiNsm6DpWLfiVavme2T3aR5XJz5RRc5pztN5en20iNHuyEogWRFl3NDPiHRVwdfw7lyjXa9i+t3wz4EIyuvTbADz74wNy7d88uoufzMED7MjwaJR2t1768Wvxjeb3a2wW+LqdzVm3fMJNcPwJ70al1RL+6edb7Q77OnEIZz43VTcxLxs3Vbc0TBrhrShZEt+jyY2vlfs/lFvO6LDUBpVyjxRCW1m8efs32bZsCAxzO7A0QgKWxqwUR7AYY4HBggADMDBjgsoABDgcGCMDMgAEuCxjgcGCAAMwMGOCygAEOBwYIwMyAAS4LGOBwYIAAzAxaEKFlaRfAAJUkSTBAAACYNzBAJUkSDBAAAOYNDFBJkgQDBACAeQMDVJIkwQABAGDewACVJEkwQAAAmDcwQCVJEgwQAADmDQxQSZIEAwRgd2gfk4fmrV0AA1SSJMEAAdgdu1oQwW6AAQ4HBgjAzIABLgsY4HB6GSB1Sp1TEjBAAPYTGOCygAEOp9gASX/5zSfNXzzyhPmzP38UBgjAngIDXBYwwOEUGSCBO8CJ0b6BfSo2GXtKDiXPHHuaPwxwWcAAhzN7Azxarcwqam3OfPloxi5+MMCyPDcxlqli7uk891sQz8z6+DSO4fz0mF0vXmt71ZyfmmNWdnw65ajTHBxn6w31lUPJYXJsH2wO3bxq5atj02fIMMDhzN8A+QJFF9VUC9bYxW+Ti+eeLswNSvLc57HsaW6lC2I0u5aF/2ztDcheO3G9dgt2v0U6h5qDM78J36x2UDIPk5DM4bk5PQ5zSPM5fLwwwOEsywDDiSYXLr5Nr+M7sSNzQoV+/4ldDKoL89ycHIU6K3NkK52fHMXt2E6SxLZq61PSmVcld4H58qpKLq/0XWdsp9b1uLj2ImZj5/3V8+PLtFhJuVXrHDTnWa0n+3fbdZ7rszpOMj9JO7bfVcnMW9K/lc+/vT7b3gK9FkS6s8st/O6uT1uY+eI9ASKHs/WEsUtpm4eNwE0PBhgEA2xhrAG6RYotfPFkj9viRAzlftELi6NDxuDQO9ikMlEZTizu6tNvVhTmFe5wc7nFvCpDSFMsyMP1xxbz8E5d5pGNNWAO+OtcPfop44Y8XY7sdaivtQv7/WYkzlsuf0Gsb+G5bImpDDDe/UmmNoskXjXH9ZsJfl5tkK0ZIL15oHGx81iMue8jXxjgcJb1O8CwWMmFSyyIsb6TX+DlQqfF4O1K6rf16as5cnXaYoZy2VbuD8h6TkoeSTu6cO3ifibKc7Fk+7Dd1jdv0zdu7rX8SfsIWZf3M6S+q7R9JjFAKpfH30HHfOI7tIYBsn6zeUzM1gwwkJvH/vMLAxzOwh6BenILmSwPaOW8jF7zd/ld9YmwrdWV5Op0xaSfWl6yHaGVSRp1WgxQiyXLw3Zb33xf37i51/In7SN4ecm8ddX3m9tmCgPU7/42YH5EmwHa0kkft+bYugFWc9y8u+0/XhjgcJZrgOwii49G3cWnnJTagsZjiP11PI43C1/Y2WdCYV5hW/6Mu0OfuUegHXnI/uQjRV+cjzVgDih2PFY95yH3Wv6kfUSmPM1TyT9b322k5rgFRhsglcm7LldWuDBr7dsQOSTm2ydW3345IodeFPZ7frpm80fnkp9Pex3Fc3rAGGCAwyk2wDfeeMO89tpr5s6dO+b69euHbYAWt0jZxZR0tF7X9dyCJR5liQUuQBeqa29Xt/C6EY9DhqHV0fp0DRgleYVtVp7NS8RzF6DWB9UNyP3hQmX9RXKxBswBn2e1nuyfb2uv5U/aR7Dt7Lxl8m+f5/00QPlPHqpFuPodlbz70/55RPZ3VT0W8bYcqrIed0MDDVDPoQel/bJzJ+nHtR/ePwxwOL0M8P79++bdd981d+/ePRgDBBMiDQPsJbtaEMFugAEOBwYIyoEBHgQwwGUBAxwODBCAmQEDXBYwwOHAAAGYGTDAZQEDHA4MEICZAQNcFjDA4cAAAZgZtCBCy9IugAEqSZJggAAAMG9ggEqSJBggAADMGxigkiQJBggAAPMGBqgkSYIBAgDAvIEBKkmSYIAAADBvYIBKkiQYIAAAzBsYoJIkCQYIAADzBgaoJEmCAQIAwLyBASpJkjZpgBAEQdB+qA8wQKsxBggAAOAwgQFawQABAGB5wACtYIAAALA8YIBWMEAAAFgeB2+Ar732mrlz5465fv06DBAAAEAxB22A1Bl1Sp1TEjBAAAAApcAArWCAAACwPGCAVjBAAABYHjBAKxggAAAsDxigFQwQAACWBwzQCgYIAADLAwZoBQMEAIDlAQO02qYBUp70bxdffPFF84//+I/uJ21TOQAAgO0BA7TahgF++umn7q/VkOmR4f385z83b7/9tvtJ21RO+6leL+49bx5//Hlzz2/ulDG57GQcd8zTX/uaefqO3+xLV867Pjb7dG7sG3eeNl/72uPmeUzOooEBWm3DAMnc6C/W/OIXvzDvvPNOQ1RO+6mexr3nH7cX7NeiHg9Xbtsit+0FcEx/oe2mclbi3nl6hPkRXbluaiySXD9j+qe27Hwjxbny++I5SPC+RNuk3lDGjKXBPfP848L8ZP6T9TWCfcljxsAArTZtgJQb3eHlzC+I9lM9qs9x5pdcCNWdi1tY2i6SbV9AY/o7xIu9K+ddj2nK40Hb9pxzJuj2PW2e5iYS69O5yc3Fbo96l+EZM5YSNh1/CPuY08w4WAOkLz786U9/6u6YXn31VXPr1q29NUB6xEnSTE8q1OWkC4onXBzuJy1G4R13qEvvcsW7cKrrt2M9H+d5ezcU6sp3+vn6T9vljeH3VdX4HauSP5HEt4rjqX8m/ST1eczqDUGIU+Uvyp6vc0vjsNixP98mGZwnaWulxkznSg49mZuC9nEOXB0+5zRGX67GsVLLtTHzuBYeMxDKwk96jBgmKdb3OVWlWdTzQ/YZt7vOZT6e+lp4+k7drk5TOy9F/KefZnk0z6187u19pzlrx5jXL7x+wSgO2gAP5Q6QPuhCv+vTDE+K6lF9TrIoRNjixy4Gd3GG+v7iqnaJhSns8xdVvEhpUXNtCutzkv4YfKGMVAtLsjiE+Go/mXzsf7RQpOGVslg/7dfNF23I/uI8cDI553KL+xmun7ruHbvY3mlrn8wB1Rc5htxjHrn86vLsmDmxLcfnyfbFfESZW6TVwAqNcXj4drKvbTz+WqCY/DWPGwj9Empf2rkl4Lm39l14jHmuPKdce78JhgEDtNq0AdJjTfrAi2Z4UlSP6nP0E725GDncBeUvFL7PlYd3j0GZ9rRdWp/D98n2so2ME7blT7+7Ec8pk09bmRq3ZR78piNXx8UozM0dN7/fl1Q5FLZni/adp/0iy/PI5SfLs/l51H3KORdea/WdEdixaA5C9fl4tRhaP/I14WJl8tJey361OvSal3G0GFp7/lq2cVKOQVscrT3tA4OBAVrt+x1g9yNQcQGFC0NeQLxeQGuvxQ3kygneluestZFlvC3/6Xdn+9XK28q0uF0LUSBXR6tL5ModzAh7tae7Ejq+tn3Yl8ujrbytX0Lbl4lHd2DJI+YEb5p+y+H6V84P2Sffzr0maFuOR3vt6mXOy1z9UBbIxdDa5/ZzZHlXHHoNJgMGaLVpAxz7O8DksaajWjy1D8HEx0HVRrUwuI2qTePNuLyw4nZhfU7YJ+o08ycofr2QxDqZGNn8bY3JHoHy/hr9E5mc+8yVLXu6Xj1tnhSvR3sL9fs0/Z6qToSNrTu/7Jg5jX0sRmZfPH58IFofoizmSeXMLOv83Ub2XFbHo73mZa44Ez/WazuPwibLncdqvE5zjoh4jbZd1y8YBQzQatMGSLmN+RQo4S40WmS84oXgLpK6PF7QnvD7mOYv0X3dzguwoz6H7Yu/B7JKP1TACI/IeJ0QQ+tHy0cpd3Mjywo/BBP7k9sBLWcqF/3l58qbhVdiYqy8da5d3dooklyL8suMmZPUJyl3PX7TQf26sso01HaM3PnBz3N53uTPZWU8mddt52WM33Jc6dxSYxT0LWOpx1hs58fs2/t6YBgwQKtNGyAx9t8BAgAAmBYYoNU2DHBjfwkGAADAIGCAVtswwADlSYZHH3Qh06OftE3lAAAAtgcM0GqbBggAAGA/gAFawQABAGB5wACtYIAAALA8YIBWMEAAAFgeMEArGCAAACwPGKAVDBAAAJYHDNAKBggAAMsDBmgFAwQAgOUBA7SCAQIAwPKAAVpt0wDp730+88wz5rHHHjPf+MY33E/apnIAAADbAwZotQ0D/Pjjj813v/td8/Wvf939+TPKl3Knn7RN5bSf6m2d81NzfHxqzv0mYMx9bvZ1fDgnwRaAAVptwwDJ3H74wx9m/9g1ldN+qidpLARTLw6bWGyGxhyTyybHsYnYxKbilrKv/Y/Ji9quVmbFtD5L9x2fssi8L9E2qQdmBwzQatMGSI836Q4vmN+zzz5rvvzlL5svfvGL7idtE7Sf6snHoY2FYMzioDF1vF2xiXHMZW5y7Ov4xuQl29J2MEG3b23Wx8cmelusf2bWK1ZO29E5wRyBAVpt2gDpd3z0mJMgs/v85z9vPve5z0XRdjBBqkf1OY2FgF3g56fH9TtdrSxc0L7N6ZrK1vbSZuTiscVA64fT2M9iuvhhn7afCNvZdto4KlVr1Lk5Pa7L3Dt3rT3V7BhL2s7XCXkl/ft5zPTjFlAWp8pTlJ36uLQricNix/58m3DwMv0OGl+jnI+jRo2ttUvytmNxdfh5R/Pgy9U4Vmq5Ni88roXHDISy8PNsbVZhImN9n1NVmkJ1MnMCDhcYoNWmDZA+6EL5EXTHx80viMoJqkf1Oa0XM7tgz9bKxRsudFeXLZ6cuAAIkrYt/Wj7Y8xqwU8W7ZA777NRLhYjvp/HoxxDnCRmW3uRq39d0ZGva8/nMdOP/Y8Mua5HKGWxftqvMxrakP3F8U48vlw8v+lQY7flkY71zJpVMo4wvth/Lq+6PDsvnNiW4/Nk+2I+oswZrQzs+oMBzg0YoNUYA6Q8ukSf9qQ8CXrsqRkglRNUj+pzGhdzvGCrxUF9B+zKvaguu8gb8H1a21w/EWV/iCn7LS2nnzyPED/XTnutte8aSy6+/Ol3Z/uR9Yi2MjVuy3jdfqXfMeNT43Eyx1lrJ/shgum5l+mdojr+XHkufkDdR7mLduG1Vp9ypbGoDluGthZAm1cfYIBWYw2wi43dAfrNZGGiffydattFHuB1tLZ+M+nHl6SIPKgtv0MjeF9t5XJ/INeu7bVKZiy5+PKn353tRytvK9PiygWbyNVvMHB8vrgd5Tj7PRG1nO6AKR/bPuzL9d9W3tYvoe3LxKM7yuQxdAKNU8wf2GtggEqSpF0a4NjfAaa/mK8u2vAYaF27lV1cbL2z5gVefAeoLA6hbaMfHqg1D1pEFFOln2xxaeZZLbKNN+Bxv4dvJzHz7VvHIvJt5CX7z/XjYstypSzGS+PwY6yPd+LxZcfBUGPn80jnqYL6W6/X9acrk/F055WdF05jH4uR2RePMR8Ir0uvxXUI9g8YoJIkaZcGOPZToNXFR++4veIF7C9er7CoxN9jUBktNuHiTi58Btunts30U6Ps5/2Fx0lBvtwtZqGNlqc2bjkOsR3yb34IxrfvHIuF5dvIS/ZPqP00y+MCzMsKPwQT++PbItao8VG5Go+Tia21k3kHXF12V8XrFeWVmRdOUp/EjEtrF59SVG9Qsu1ggHsPDFBJkrRLAyTG/DvAWUGLDX+XDQAAEwEDVJIk7doA9/ovwWwYflfZ+J0UAABMBAxQSZK0awMM0ONN+h0ffdAFfwsUAACmAwaoJEnaFwMEAACwGWCASpIkGCAAAMwbGKCSJAkGCAAA8wYGqCRJggECAMC8gQEqSZJggAAAMG9ggEqSJBggAADMGxigkiQJBggAAPMGBqgkSYIBArA7nv3bv4cWpl0AA1SSJMEAAdgdu1oQwW6AAQ4HBgjAzIABLgsY4HBggADMDBjgsoABDgcGCMDMgAEuCxjgcGCAU3J+Yo6OTvTvTZsD7DvkRn3L0tznacfAAJcFDHA48zdAWmzj1wOtzNHJBMtubgEfs7CLPBOT8fuS3Hlfou0kY2xAX9B6ZHqFzs1HrhxMQr8F0R5X9qW1/IuTo+hEFF98q37572DSHBz8C3u38s24Sg6bZML5hAEOZ/YGmC7a9iTf5BfEjlnYZVtvai5dt29t1kdsLLG+NKYNjdHlM9H3C8qxgkkpXRCj2bUs/PT9km5xtoZUn1Z0zk3zje1qDs78tvddliXzMDkTzicMcDgLMMDMheQNpnoH5g3EL8wn7ktlbbvGok8nqi8PC3gSx0ot9zFkfCoL8JiBUBZ+0sIQrppY3+dUleq4umSgIR9urCIfKot5B2OlPuq2boxaPRnPb/eeJ8KVc2MHpfRaEOlOJLfwu7sU7dw6N6fH0xigQ+Rwtp4wdilt87Bxxs0nDHA4szfA+A3pyV2RMI2wUPvFmFel9nE7GFCo740h7s+Un58c1e1E/Ehsy/F5sn0xH1HWHCPD9cvMJLzDbuSTmRf5OldPxottes5TtZHmDIqZygDj3Z9karNI4lXnRHyjxM+bTbJLAxzZNwxwOMv5EIxb9L1J+IWaX2SNO5YAu+s6W6d3OvHOzO21tJXn4gfUfd5o+L7wWqvPx8hp1KW4dixnopzqafMS9vEctHqyn7Ddpzz0BwYziQFSuXos6NyZ+A6tYYCs32weEzPShIYzfj5hgMNZjgE6FEPhqOXn5uSILkDbNuxrW8Bz5W39Etq+TDy6U1qf5GKJBYRoxKY6GQNUY1r4vlw9WR62+5RvY7GbOVMYoH73N36xVmkzQFs66ePWHDsxwGnmEwY4nNkb4BG/G4oLLp14yqMVuSB7nOGs1/WnK5M49WM69whPiZ88AlXiOxr7WIzMvvi7OHWMDFlGd4qhrRK3MS9EUjdTT8aL21S/xzxVG9YM6zagnNEGSGWNN1FUVrhYa+3bEDkk5tsnVt9+OSKHXgzp17WZxthhgMOZvQGesA9+1B/qsLgFlu2jBVku4AFXl53gvF547Gh1RCYZypP4vm0uPpHUJ4lcZbtgYva/7BgDjdgt+ci6fDy8rlZPqxO2+8wT4cphgEMoXRDlP3mo3nvQHVfz7k/75xHq7weJHobQlkNV1sMkBhqgnkMPBvTbaz47gAEOZ2GPQBeKNCYwa3a1IILdAAMcDgxwCcAAFwUMcFnAAIcDAwRgZsAAlwUMcDgwQABmBgxwWcAAhwMDBGBmwACXBQxwODBAAGYGLYjQsrQLYIBKkiQYIAAAzBsYoJIkCQYIAADzBgaoJEmCAQIAwLxZlAH+9Kc/NXfv3jWvvvqquXXrFgwQAAAWzGIMkMAdIAAAgAAMUEmSBAMEAIB5AwNUkiTBAAHYHdrH5KF5axfAAJUkSTBAAHbHrhZEsBtggMOBAQIwM2CAywIGOBwYIAAzAwa4LGCAw4EBAjAzYIDLAgY4HBjglBza9+7hewJnCQxwWcAAhzN/A6RFfrUyK6+jkwmW+5xxjDEUkSdpfZbuS3LnfYm2xWOUMbZhhrvoc2H0WxDPzPr4NB6D89Pj5Bx0ohPx/NQcs7Lj0ymPWpqD42y9ob5yKDlMju2DzaGb14RhOcAAhzN7A1yvjkztB/YEa5x0EzJmQZdtadteJC5dt29t1kdsLLE+XVQDx8j7lP1vim31s2BKF8Rodi2L7tnaG5A1pPq0onPu2EzhS2oOzvzWtpftUDIPk5DM4bk5Pa7ncEwOMMDhLMAAMxcSLcR0wjl5A/GL84m96N0F6Orw9nTh+3JuHDGOlVruY8j4VBbgMQOhLPykhSFcQbG+z6kqzXJ+clTnKMZ7bv87OQr7/B0k7cvUT+Ynbleq01P6k/2s11X/ri8+BjamJA9Wx5Vz4weBXgsi3dnlFl1316edW+niPRqRw9l6wtiltM3DRlCu24E5wACHM3sDpHewbvFM7orEyecX8mohZo8eLdQ+bgcDCvVdHPGoUil3ZhDaifiR2Jbj82T7Yj6irDnGFhrjsCT9F86P3Ka4MQZDNe70tTrPuXmsNmCAGaYyQDom6uPHqc0iiVcd8/AmiRTPi02yNQOkNw80LuWNBQwQBtjGEAOM0KJKFxRdTX7h5hcZv6NJTkC2eJ+txZ2TrN9WnosfUPc1DTDbB8HHKKH6fLwyhnzN6zop+bdtyxi5fsLrtnl2pRYXU1k4QMIkBkjl6lzTOTnxHVrDAFm/2TwmZqD5DEeZx4E5wACHsxwDdCiGwlHL6bEdXYC2rVy4tQU6V97WL6Hty8SjO6H1SS6WWEAI1z+7W9Li5l5zZHlum35q/bW9tv/PzrPbb3FxxdhAgykMUL/7UxbtKWgzQFs66ePWHFs3wGqOk/eqMEAYYBtDDPCIn2FxQaWLTHm0IhdcjzMc+n1VWNGTOPVC7x7RKfGTR6BKfEdjH4uR2Rfv4tQxMkRZzJOX0+u48BTOT25blNfz4jbqfpR6yTyLPOI8VhupyYLIaAOkssabKCorNCKtfRsih8R8+8Tq2y9H5NCLwn7PT9ds/ujcxh2gFAywhSEGyD90UX8Yw+IWULZPWbgjfNEmeL3w2NEqfqgj1InxfdtcfCKpT8rcQQWoX1eWfrAkacegRSXUST58wuKGOs0PwVgp9Rt5sW21v6pW3Y8or/oUC0mShzgGMECV0gVR/pOH6r1F9Tsqefcn65LU3w8SPYyoLYeqrMfd30AD1HPoQWm/bK2Q/YzJAQY4nIU9AgVg/uxqQQS7AQY4HBggADMDBrgsYIDDgQECMDNggMsCBjgcGCAAMwMGuCxggMNZUVIlevbZZ823v/1tc/XqVfPUU0/BAAHYU2CAywIGOJyVloSmjz76yHzwwQfm3r175vz8HAYIwJ5CCyK0LO0CGKCSJAkGCAAA8wYGqCRJggECAMC8gQEqSZJggAAAMG9ggEqSJBggAADMGxigkiQJBggAAPMGBqgkSYIBAgDAvIEBKkmSYIAAADBvYIBKkiQYIAAAzBsYoJIkaZMGCEEQBO2H+gADtBpjgAAAAA4TGKAVDBAAAJYHDNAKBggAAMsDBmgFAwQAgOUBA7SCAQIAwPKAAVrBAAEAYHnAAK1ggAAAsDxggFYwQAAAWB4wQCsYIAAALA8YoBUMEAAAlgcM0AoGCAAAywMGaAUDBACA5QEDtIIBAgDA8oABWsEAAQBgecAArWCAAACwPGCAVjBAAABYHjBAKxggAAAsDxigFQwQgMOErl1o2RoDtdc8gQsGCADYS0oWMGi+ggEeoAE+9NBDvQUAaELXLq0D0DIFAzxQA+wDDBAAHRjgsgUDhAG2c35qjo9PzbnfbNC1f1ucrc1qtXJan/mynXJm1lPkMnZ+9+X47Cl07X744YfQQgUDXKABpgviuTk9PjanuRUyLKC5hXQvFlgyGz+GXeSj9Hm2nsiIx44ntN+L47R/wACXLRjgAg0wMbyuhXHs/m1AOazW1gZnyNj53Yfjs8fQtUtrALRl3f6muXjxm+a2tm+LggHaSViaAZ6fHpvj4IBn6/iaysNjxJW8o+ILqTOcUM/Kl7e1P7V3RCvVpKpHhaGdu2tK4vs2SRxWV7R3asvTx3H7ibCdxK/6VMfjEDmfsphJn125p7TOf1UlktT1+4uOX5LLTN809ICu3fv373fq1pWLbG5X5uKVW2q9Vt26Yhf9K+aWtm9p2pO5gAEu0ADd78v8Cpx9VBfqyAXUL/6xTSwX8Pa8fgI9fpX70vhuUdfiUPzQL8+hK09el+Dl2Twtcc6UnDN9FuWeQ86/L3a4eLV5na0VI5Pt+c+2cS6MEgN05pcs1s+Yy3YOB5kgVAkG6AQDHMBoA3QLNS2atJizxdMvjvGdrlw4+U/fJFmg29q7ygJtnxafctXKw7b2Ole/tJygspLx5GK49h25c1z9gv7c8aM6wvja2sufvsnSoWv3l7/8ZYvI7C6aKzdF+c1qAb/pfl42ly/W8375mVCvMspYfsW3Ce3jvsvmGRbzymXWJsRK6tf53OR3piE2U7I/tHOxfJ9OlGe1na2v5nXTXGHjDuVqDOonGYOVzzdXv2tsU2iWBnj37l1TojfffNO8/vrr5uWXXzYvvvjiggyQbhCOzemZXQzDrYBbPNljvtzCKRdQXt7W3hcnaPtkmYs7wADlXVYoz8XRykvH0xqj0ABd3Z7zx42wq31RvOVB1+7777+f181HzYULj5qbjX3XnGlco/2rC+bRm7782mV7PGz5+zfNoxesIVxjbWIsalvvu/noBbO6fK3az8pdrFifYoo4rn5dfu0yq6OJ4lE/9vU1a2ZJP748USjP5iXqavMUY6djzs5r0mePsQ3ULA1Qc3pNNAF09/fWW285I1ySAbpHZPaEjI/CxMLoHt+pCyctuvVC26hXFWfLU3o+AuVx+Lb6Os0zltNPdueUzVNsx3r2v0GPQFtiO3L9Zequ64HZfOw46c1MW3v509dbOpMYYLKfyq0hXlPahbqyTVjstfJQ355X9V0SiQyhMpXqtW8jJduG+NGYyFyYgWv1c3nxbf4moG8MrX7J2CYQDHCpBugW6/QRGv0+MJyEx+t1fuH05pnU62pP7TRov29DcuaRlPkcZRy+nXvN8nTy5c4cfFlbnup4aAfV9eWk0g/BxNhKX0T5/FVGG+t6Myw6fpm+lwpdu7QA5XXNXKLF/YYov1Et4DfCT1nfG2Bd3tKGtleXzDWtXKvfEPVJx93G4OUuLss9iXPD3qFSfds2lOXqy/4bcVbm0jW2r0+MXP1QLze2iQQDXKwBLozwoRAAGHTt0hrQphuPXLB3JY+YG7HsqluULzxyw9y78YhdsNm+q5d83RvmETKGq6GNVaxbtQ/7XPxLV5uxMvV5vEuUg9um/i6YR26k+3k8OQ7avnTpUjWOtvrZvFjuyr4khhtDnV8uNi9Xx0b1rRle9fU7tzsEA7STcIgG2FdLhN8R4SP/QKPEAEluYY7nEjMjt+Dy80wuxqzNI3Y7LPbJPt+GypgZJNuyH1deGWMoi0bGdPUS209mJ+MLs1DrZ/NK+w/jyPZJbw6Ucr1+Zmwy567tDsEA7SQcmgECAKaBrt133313uK4/bBfsh811bR+094IBwgABWCx07b7zzjvD9ePKAH+s7YP2XrM0wFdeecWUiP75w0svvWRu375tXnjhBRggAAtjtAFCB61ZGqD/2Ql1Rp1S55QEDBCAZUHX7ttvvw0tVDBAGCAAiwUGuGzBAGGAACwWunahZWsM1F7zBC4YIAAAgNkBA7SCAQIAwPKAAVrBAAEAYHnAAK1ggAAAsDxggFYwQAAAWB4wQCsYIAAALA8YoBUMEAAAlgcM0AoGCAAAywMGaAUDBACA5QEDtIIBAgDA8oABWsEAAQBgecAArWCAAACwPGCAVjBAAABYHjBAKxggAAAsDxigFU0CBEEQtDxpnsA1ewOEIAiCIE0wQAiCIGiRggFCEARBixQMEIIgCFqkYIAQBEHQIgUDhCAIghYpGCAEQRC0SMEAIQiCoEUKBghB0E707/67gTqkzRuX9o+/oVTavAXBACEI2olKFvglq9QAtXKoEgwQgqC9FC3wH330EZRRqQFqbaFKMEAIgvZSMMB2wQDHCwYIQdBeihb4Dz/8EMqo1AC1tlAlGCAEQXspGGC7YIDjBQOEIGgvRQv8Bx98AGVUaoBa273V7W+aixe/aW5r+zYgGCAEQXspWuDv378/gW6ZKxdXZnXxirml7h+hW1fsgr2BuAUqNUCtbbGeuWxWKzt3QZef0etNpS3PJwwQgqC91GQG6BbVy+byxYvmyi1l/xjN2ABvXbloTe+yeYaVPXM53Z5cMMAyYIAQNG/RAv/LX/5ytG7ahfzilZt28V65n/W+Z8xldndz+RlbdtMuwLHMGuZNX+YMVNT95c3qztKXUWzqK2yn7a+YK7Z/ZygstzEqNUCtbbdobD5/ZX/3OCtV80TqM9dXzM2iPsbPJQwQgqC9FC3w77///kjdNI9euGAevWlfX7tsVhceNTdjuV2Ir/G61+wifdlcC9s3HzUXqD79XPkYVE5xQr1QJ7ThonqXr1V1aNFP+hqvUgPU2nbK5czmok25ccb57jnX2nxuaC5hgBAE7aUmMcBkQaVF1xuZttD6xbW+66juMq416rbEkTFon9bXBNq4AbblXDLOsK3Fku2dxFzLOrlYIwQDhCBoL0ULPF3bY3Tj0Qtsga104dEb5r0b1UJ6g9fXytTya+YSGeANsY9eh3LeLhd3pEoNUGvbLTZGua90nG3j18p4Of3cwlzCACEI2kvRAn/v3r0RumEeubAyl66ysquX7J3EI+aGtu/eVbvoyzKrG4/YRZfa+O0Yw+9bXTJXlXo3HrHmS9uy/UQqNUCtbYlc/mFsXlcv2e3SccbtAXNd2sdIwQAhCNpLjTZAdbGkhfeCeeSG38/uDN1iLMriosvLGqZQlV945EZ87batWWiL+VTatAGSKhOsx7S6dNWVF42Tb4s5bJ1r32YbcwkDhCBoL0UL/Lvvvrt7XX/YLroPm+vavh2q1AC1tlAlGCAEQXspWuDfeeed3evHlQH+WNu3Q5UaoNYWqgQDhCBoL7U3BringgGOFwwQgqC9FC3wb7/9NpRRqQFqbaFKMEAIgvZSMMB2wQDHCwYIQdBeihZ4qF3avHHRAg+1S5u3IBggBEEQtEjBACEIgqBFCgYIQRAELVJbN8C7d++aEr355pvm9ddfNy+//LJ58cUXYYAQBEHQpOoyQPKeV155xbzxxhvOkzSv6qOV9p1NmugvedOfsnnrrbecEcIAIQiCoCnVZYDkPeRB5EXkSZpX9REMEIIgCNoLwQAhCIKgRQoGCEEQBC1SszFACIIgCOorzVNIB2OAEARBEDSlNmKA9JHSEtE/f3jppZfM7du3zQsvvAADhCAIgrYm8hzyHvKgO3fuOE/SvKqPev1D+N/97nfmk08+cc4LA4QgCIK2JfIc8h7yIPKirf8lGOr0N7/5jbl//z4MEIIgCNqayHM++OAD50E7M8BPP/3UfVoHBghBEARtS+Q55D2//e1vd2eAn332mfn1r38NA4QgCIK2JvIc8h7yoK0bIMHvAikZCIIgCNqWyHumMj+i9x0g/RVuSoKcmG5H6Zks/WKS/ko3BEEQBE0p8hfyGfIb8h3yH/KhKYxw0B0giW5D6Vks/UKSPpVDX1EBQRAEQVOK/IV8hvwmPP6cwvyIXgZIUKfcCIPIkSEIgiBoSkmvCR40Bb0NMBCSgCAIgqBtaUoGGyAAAABwyMAAAQAALBIYIAAAgAVizP8HyJEXEAY+xd4AAAAASUVORK5CYII=", "image", "." + "jpg");
        } catch (Exception ex) {
            Util.log(TAG, "main ERROR", ex);
        }
    }

    public String encryptPassword(String password) {
        String encryptMD5 = DigestUtils.md5Hex(password);
//        String encryptMD5 = "";
        //System.out.println("md5:" + encryptMD5);

        return encryptMD5;
    }

    public static void log(String TAG, String text, Throwable e) {
        log(TAG, text + " - " + printException(e));
    }
    
    public static void log(String TAG, String text) {
        String path = "";
        try {
            path = getFileLogLocation();
            
            File f = new File(path);
            if (!f.exists()) {
                f.createNewFile();
            }
            
            String linea = sdf.format(new Date()) + " - [" + TAG + "] " + text+"\n";
            System.out.println(linea);
            Files.write(Paths.get(path), (linea).getBytes(), StandardOpenOption.APPEND);
        }catch (IOException e) {
            System.err.println(Util.TAG + " Cannot write file " + path + " - " + printException(e));
        }
    }

    public static String resultSetToJson(ResultSet rs) throws SQLException {
        List<Map<String, Object>> resultList = new ArrayList<>();

        // Get the metadata
        var metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        while (rs.next()) {
            Map<String, Object> row = new HashMap<>();
            for (int i = 1; i <= columnCount; i++) {
                String columnName = metaData.getColumnName(i);
                Object value = rs.getObject(i);
                row.put(columnName, value);
            }
            resultList.add(row);
        }

        // Convert the list to JSON
        Gson gson = new Gson();
        Type type = new TypeToken<List<Map<String, Object>>>() {}.getType();
        return gson.toJson(resultList, type);
    }
    
    public static String getFileLogLocation() {
        return FILE_LOG_LOCATION + FILE_LOG_NAME + ENVIRONTMENT_NAME + FILE_LOG_EXTENSION;
    }
    
    public static String printException(Throwable e) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        e.printStackTrace(pw);
        return sw.toString();
    }

    public static int createImage(String ruta, String encode, String nombreImg, String extension) throws IOException {
        //  Scanner s=new Scanner(System.in);
        String rutaFinal = null;

        int error = 0;
        rutaFinal = ruta;
        try {
            //Valida la ruta del parametro
            if (rutaFinal == null) {
                rutaFinal = "/tmp/";
            } else {
                rutaFinal = ruta;
            }

            System.out.println("Enter base64 string to be converted to image");
            String base64 = encode;
            //convierte la imagen de Base64 to byte
            byte[] base64Val = convertToImg(encode);
            //Escribe lo bytes al archivo final
            writeByteToImageFile(base64Val, ruta +"/"+ nombreImg +"."+ extension);
            System.out.println("Saved the base64 as image in current directory with name " + nombreImg + extension);

        } catch (Exception ex) {
            error = -1;
            Util.log(TAG, "crearImangen ERROR", ex);
        }
        return error;
    }

    public static byte[] convertToImg(String base6) throws IOException {
        return Base64.decodeBase64(base6);
    }

    public static void writeByteToImageFile(byte[] imgBytes, String imgFileName) throws IOException {
        File imgFile = new File(imgFileName);
//		BufferedImage img = ImageIO.read(new ByteArrayInputStream(imgBytes));
//		ImageIO.write(img, "jpg", imgFile);

        FileOutputStream fop = new FileOutputStream(imgFile);

        fop.write(imgBytes);
        fop.flush();
        fop.close();
    }

    public static int writeJsonToFile(String ruta, String nombreFile, String jsonString) {
        int error = 0;
        // try-with-resources statement based on post comment below :)
        try (FileWriter file = new FileWriter(ruta + "/" + nombreFile)) {
            file.write(jsonString);
            System.out.println("Successfully Copied JSON Object to File...");
            error = 0;
        } catch (IOException ex) {
            error = -1;
            Util.log(TAG, "writeJsonToFile ERROR", ex);
        }
        return error;
    }
    
    public static String getServerName(String method, WebServiceContext wsContext) {
        try {
            if("".equals(SERVER_NAME)) {        
                MessageContext msgCtxt = wsContext.getMessageContext();
                HttpServletRequest req = (HttpServletRequest)msgCtxt.get(MessageContext.SERVLET_REQUEST);
                SERVER_NAME = req.getServerName();
            }
            
        } catch(Exception ex) {            
            SERVER_NAME = "";
            
            Util.log(TAG, "getServerName ERROR" + method, ex);
        }
        
        getEnvironmentName();

        /**
         * 21/09/2023
         * Se especifica el server name en EPA, ya que
         * actualmente no se evidencia que llegue
         * correctamente el nombre al servicio web
         */
        //return "wsapp-epa-prd.arqbs.com";
        //return "wsapp-epa-sqa.arqbs.com";

        return SERVER_NAME;
    }
    
    public static String getEnvironmentName(
//            String serverName
    ) {
        try {
            /*
            if(!"".equals(serverName)) {
                int index = serverName.indexOf(".");

                serverName = serverName.substring(0, index);
                String[] split = serverName.split("-");  

                if(split.length >= 3) {
                    ENVIRONTMENT_NAME = split[2].toUpperCase();
                } else {
                    return "";
                }
            }
             */
            Util.log(TAG, "getEnvironmentName: " + ENVIRONTMENT_NAME);
            
            return ENVIRONTMENT_NAME;
        } catch(Exception ex) {
            
            Util.log(TAG, "getEnvironmentName ERROR", ex);
                       
            return "";
        }
    }
    
    public static void deleteLocalDirectory(String ruta) throws IOException {
        
        File f = new File(ruta);
        if (f.exists() && f.isDirectory()) {
            System.out.println("Directorio existe, eliminando...");
            FileUtils.deleteDirectory(f);
            System.out.println("Eliminado ok");
        }
    }
}
