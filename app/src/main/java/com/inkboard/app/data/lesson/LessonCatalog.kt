package com.inkboard.app.data.lesson

import com.inkboard.app.domain.lesson.Lesson
import com.inkboard.app.domain.lesson.LessonStep
import com.inkboard.app.domain.lesson.LessonType

object LessonCatalog {
    val lessons: List<Lesson> = listOf(
        // —— 简笔画临摹 ——
        Lesson(
            id = "trace_sketch_chick",
            title = "简笔小鸡",
            description = "圆滚滚的小鸡，跟着线稿临摹",
            type = LessonType.TRACING,
            difficulty = 1,
            coverAsset = "sketch_chick",
            referenceAsset = "sketch_chick",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_duck",
            title = "简笔小鸭",
            description = "扁嘴小鸭，练习椭圆与曲线",
            type = LessonType.TRACING,
            difficulty = 1,
            coverAsset = "sketch_duck",
            referenceAsset = "sketch_duck",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_puppy",
            title = "简笔小狗",
            description = "垂耳小狗，适合入门临摹",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_puppy",
            referenceAsset = "sketch_puppy",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_bunny",
            title = "简笔小兔",
            description = "长耳朵兔子，画出胡须和绒尾",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_bunny",
            referenceAsset = "sketch_bunny",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_piggy",
            title = "简笔小猪",
            description = "圆鼻子小猪，练习弧线卷尾",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_piggy",
            referenceAsset = "sketch_piggy",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_panda",
            title = "简笔熊猫",
            description = "经典国宝造型，眼圈是关键",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_panda",
            referenceAsset = "sketch_panda",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_penguin",
            title = "简笔企鹅",
            description = "肚皮与脚蹼的对称练习",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_penguin",
            referenceAsset = "sketch_penguin",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_fox",
            title = "简笔小狐",
            description = "尖耳狐狸与蓬松大尾巴",
            type = LessonType.TRACING,
            difficulty = 3,
            coverAsset = "sketch_fox",
            referenceAsset = "sketch_fox",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_teddy",
            title = "简笔小熊",
            description = "圆耳朵泰迪熊，温柔可爱",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_teddy",
            referenceAsset = "sketch_teddy",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_goldfish",
            title = "简笔金鱼",
            description = "流线鱼身、尾巴与气泡",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_goldfish",
            referenceAsset = "sketch_goldfish",
            canvasWidth = 1600,
            canvasHeight = 1200
        ),
        Lesson(
            id = "trace_sketch_whale",
            title = "简笔鲸鱼",
            description = "大海鲸与喷水弧线",
            type = LessonType.TRACING,
            difficulty = 3,
            coverAsset = "sketch_whale",
            referenceAsset = "sketch_whale",
            canvasWidth = 1600,
            canvasHeight = 1200
        ),
        Lesson(
            id = "trace_sketch_snail",
            title = "简笔蜗牛",
            description = "螺旋壳是临摹重点",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_snail",
            referenceAsset = "sketch_snail",
            canvasWidth = 1600,
            canvasHeight = 1200
        ),
        Lesson(
            id = "trace_sketch_apple",
            title = "简笔苹果",
            description = "果身、梗和叶子一笔成形",
            type = LessonType.TRACING,
            difficulty = 1,
            coverAsset = "sketch_apple",
            referenceAsset = "sketch_apple",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_strawberry",
            title = "简笔草莓",
            description = "果形、叶子和籽点练习",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_strawberry",
            referenceAsset = "sketch_strawberry",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_icecream",
            title = "简笔冰淇淋",
            description = "双球甜筒，甜品简笔画",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_icecream",
            referenceAsset = "sketch_icecream",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_cupcake",
            title = "简笔纸杯蛋糕",
            description = "奶油卷与蛋糕纸褶皱",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_cupcake",
            referenceAsset = "sketch_cupcake",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_mushroom",
            title = "简笔蘑菇",
            description = "伞盖圆点与短柄",
            type = LessonType.TRACING,
            difficulty = 1,
            coverAsset = "sketch_mushroom",
            referenceAsset = "sketch_mushroom",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_cactus",
            title = "简笔仙人掌",
            description = "盆栽仙人掌，带点小表情",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_cactus",
            referenceAsset = "sketch_cactus",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_sketch_plane",
            title = "简笔小飞机",
            description = "机翼、尾翼与螺旋桨",
            type = LessonType.TRACING,
            difficulty = 3,
            coverAsset = "sketch_plane",
            referenceAsset = "sketch_plane",
            canvasWidth = 1600,
            canvasHeight = 1200
        ),
        Lesson(
            id = "trace_sketch_rainbow",
            title = "简笔彩虹",
            description = "多层圆弧与云朵太阳",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "sketch_rainbow",
            referenceAsset = "sketch_rainbow",
            canvasWidth = 1600,
            canvasHeight = 1200
        ),
        Lesson(
            id = "color_sketch_chick",
            title = "给小鸡涂色",
            description = "临摹学会后，给小鸡涂上颜色",
            type = LessonType.COLORING,
            difficulty = 1,
            coverAsset = "sketch_chick",
            lineArtAsset = "sketch_chick",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_sketch_panda",
            title = "给熊猫涂色",
            description = "黑白经典，也可换成彩色创意",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "sketch_panda",
            lineArtAsset = "sketch_panda",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_sketch_icecream",
            title = "给冰淇淋涂色",
            description = "甜筒和冰淇淋球分区上色",
            type = LessonType.COLORING,
            difficulty = 1,
            coverAsset = "sketch_icecream",
            lineArtAsset = "sketch_icecream",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),

        // —— 初级 ——
        Lesson(
            id = "color_balloon",
            title = "彩色气球",
            description = "给线稿气球填上喜欢的颜色",
            type = LessonType.COLORING,
            difficulty = 1,
            coverAsset = "balloon",
            lineArtAsset = "balloon",
            canvasWidth = 1400,
            canvasHeight = 1400
        ),
        Lesson(
            id = "color_house",
            title = "小房子",
            description = "为房子和草地涂色",
            type = LessonType.COLORING,
            difficulty = 1,
            coverAsset = "house",
            lineArtAsset = "house",
            canvasWidth = 1600,
            canvasHeight = 1200
        ),
        Lesson(
            id = "color_flower",
            title = "小花朵",
            description = "给花瓣和花心涂色",
            type = LessonType.COLORING,
            difficulty = 1,
            coverAsset = "flower",
            lineArtAsset = "flower",
            canvasWidth = 1400,
            canvasHeight = 1400
        ),
        Lesson(
            id = "trace_circle",
            title = "描圆练习",
            description = "沿着虚线把圆形描完整",
            type = LessonType.TRACING,
            difficulty = 1,
            coverAsset = "circle",
            referenceAsset = "circle",
            canvasWidth = 1200,
            canvasHeight = 1200
        ),
        Lesson(
            id = "step_sun",
            title = "阳光微笑",
            description = "圆脸、光线、表情三步完成",
            type = LessonType.STEP_BY_STEP,
            difficulty = 1,
            coverAsset = "sun",
            referenceAsset = "sun",
            canvasWidth = 1200,
            canvasHeight = 1200,
            steps = listOf(
                LessonStep("圆脸", "画一个大圆", "sun_step1"),
                LessonStep("光线", "围着圆画放射线", "sun_step2"),
                LessonStep("表情", "点上眼睛和微笑", "sun_step3")
            )
        ),

        // —— 中级 ——
        Lesson(
            id = "color_car",
            title = "小汽车",
            description = "给车身、车窗和轮子分区涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "car",
            lineArtAsset = "car",
            canvasWidth = 1600,
            canvasHeight = 1200
        ),
        Lesson(
            id = "color_robot",
            title = "小机器人",
            description = "金属感部件可以试试冷暖对比色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "robot",
            lineArtAsset = "robot",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_castle",
            title = "童话城堡",
            description = "塔楼、旗帜与城墙，练习分区涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "castle",
            lineArtAsset = "castle",
            canvasWidth = 1600,
            canvasHeight = 1400
        ),
        Lesson(
            id = "trace_star",
            title = "五角星描摹",
            description = "沿着虚线描出锐利的星形折线",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "star",
            referenceAsset = "star",
            canvasWidth = 1200,
            canvasHeight = 1200
        ),
        Lesson(
            id = "trace_bird",
            title = "小鸟轮廓",
            description = "临摹鸟身、翅膀与喙的外形",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "bird",
            referenceAsset = "bird",
            canvasWidth = 1400,
            canvasHeight = 1200
        ),
        Lesson(
            id = "trace_wave",
            title = "波浪曲线",
            description = "练习流畅的连续波浪线",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "wave",
            referenceAsset = "wave",
            canvasWidth = 1600,
            canvasHeight = 1200
        ),
        Lesson(
            id = "trace_cat",
            title = "小猫轮廓",
            description = "跟着范画描出小猫的外形",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "cat",
            referenceAsset = "cat",
            canvasWidth = 1400,
            canvasHeight = 1400
        ),
        Lesson(
            id = "step_fish",
            title = "画一条鱼",
            description = "分三步学会画小鱼",
            type = LessonType.STEP_BY_STEP,
            difficulty = 2,
            coverAsset = "fish",
            referenceAsset = "fish",
            canvasWidth = 1600,
            canvasHeight = 1200,
            steps = listOf(
                LessonStep("身体", "先画一个横向的椭圆当作鱼身", "fish_step1"),
                LessonStep("尾巴", "在左侧加上三角形尾巴", "fish_step2"),
                LessonStep("细节", "画上眼睛、鳍和气泡", "fish_step3")
            )
        ),
        Lesson(
            id = "step_tree",
            title = "一棵树",
            description = "树干、树冠、再到草地",
            type = LessonType.STEP_BY_STEP,
            difficulty = 2,
            coverAsset = "tree",
            referenceAsset = "tree",
            canvasWidth = 1200,
            canvasHeight = 1600,
            steps = listOf(
                LessonStep("树干", "画两条竖线组成树干", "tree_step1"),
                LessonStep("树冠", "在上方画云朵形树冠", "tree_step2"),
                LessonStep("草地", "补上地面和简单点缀", "tree_step3")
            )
        ),
        Lesson(
            id = "step_car",
            title = "画小汽车",
            description = "车身、轮子、车窗三步完成",
            type = LessonType.STEP_BY_STEP,
            difficulty = 2,
            coverAsset = "car",
            referenceAsset = "car",
            canvasWidth = 1600,
            canvasHeight = 1200,
            steps = listOf(
                LessonStep("车身", "画出流线型的汽车轮廓", "car_step1"),
                LessonStep("轮子", "加上两个圆轮与轮心", "car_step2"),
                LessonStep("细节", "画上车窗、中柱和车灯", "car_step3")
            )
        ),
        Lesson(
            id = "step_butterfly",
            title = "翩翩蝴蝶",
            description = "身体、翅膀、花纹分步示范",
            type = LessonType.STEP_BY_STEP,
            difficulty = 3,
            coverAsset = "butterfly",
            referenceAsset = "butterfly",
            canvasWidth = 1400,
            canvasHeight = 1400,
            steps = listOf(
                LessonStep("身体", "先画中间的身体轴线", "butterfly_step1"),
                LessonStep("翅膀", "左右对称画出四片翅膀", "butterfly_step2"),
                LessonStep("花纹", "点上翅斑并加上触角", "butterfly_step3")
            )
        ),
        Lesson(
            id = "step_boat",
            title = "海上帆船",
            description = "船体、桅杆、船帆与海浪",
            type = LessonType.STEP_BY_STEP,
            difficulty = 3,
            coverAsset = "boat",
            referenceAsset = "boat",
            canvasWidth = 1600,
            canvasHeight = 1400,
            steps = listOf(
                LessonStep("船体", "先画梯形船身", "boat_step1"),
                LessonStep("桅杆", "从船中央立起桅杆", "boat_step2"),
                LessonStep("船帆", "左右各加一面三角帆", "boat_step3"),
                LessonStep("海浪", "画上波浪和旗角", "boat_step4")
            )
        ),

        // —— 高级 ——
        Lesson(
            id = "color_city",
            title = "城市街景",
            description = "多层建筑与窗户，练习大面积分区",
            type = LessonType.COLORING,
            difficulty = 4,
            coverAsset = "city",
            lineArtAsset = "city",
            canvasWidth = 1800,
            canvasHeight = 1200
        ),
        Lesson(
            id = "color_dragon",
            title = "飞龙线稿",
            description = "复杂曲线轮廓，适合水彩叠色",
            type = LessonType.COLORING,
            difficulty = 5,
            coverAsset = "dragon",
            lineArtAsset = "dragon",
            canvasWidth = 1800,
            canvasHeight = 1200
        ),
        Lesson(
            id = "trace_face",
            title = "五官比例",
            description = "临摹脸型与眼鼻口的基本位置",
            type = LessonType.TRACING,
            difficulty = 4,
            coverAsset = "face",
            referenceAsset = "face",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_landscape",
            title = "山景临摹",
            description = "远山、近丘与前景层次",
            type = LessonType.TRACING,
            difficulty = 4,
            coverAsset = "landscape",
            referenceAsset = "landscape",
            canvasWidth = 1800,
            canvasHeight = 1200
        ),
        Lesson(
            id = "step_owl",
            title = "猫头鹰",
            description = "身形、大眼、耳羽到翅膀四步",
            type = LessonType.STEP_BY_STEP,
            difficulty = 4,
            coverAsset = "owl",
            referenceAsset = "owl",
            canvasWidth = 1400,
            canvasHeight = 1600,
            steps = listOf(
                LessonStep("身形", "画一个竖立的大椭圆", "owl_step1"),
                LessonStep("眼睛", "画上对称的大圆眼睛", "owl_step2"),
                LessonStep("五官", "加喙与头顶耳羽", "owl_step3"),
                LessonStep("翅足", "画翅膀弧线与爪子", "owl_step4")
            )
        ),
        Lesson(
            id = "step_landscape",
            title = "风景构图",
            description = "远山、近丘、天空与点景",
            type = LessonType.STEP_BY_STEP,
            difficulty = 4,
            coverAsset = "landscape",
            referenceAsset = "landscape",
            canvasWidth = 1800,
            canvasHeight = 1200,
            steps = listOf(
                LessonStep("远山", "用折线勾出远山轮廓", "landscape_step1"),
                LessonStep("近丘", "在前方加柔和的山丘", "landscape_step2"),
                LessonStep("天空", "画上太阳与地平线", "landscape_step3"),
                LessonStep("点景", "补上小树和小屋", "landscape_step4")
            )
        ),
        Lesson(
            id = "step_face",
            title = "画一张脸",
            description = "脸型、眼睛、五官到发型",
            type = LessonType.STEP_BY_STEP,
            difficulty = 5,
            coverAsset = "face",
            referenceAsset = "face",
            canvasWidth = 1400,
            canvasHeight = 1600,
            steps = listOf(
                LessonStep("脸型", "先画竖椭圆作为脸的外轮廓", "face_step1"),
                LessonStep("眼睛", "在中线附近画左右眼睛", "face_step2"),
                LessonStep("鼻嘴", "加上鼻子和微笑嘴型", "face_step3"),
                LessonStep("发型", "画头发、耳朵与眉毛", "face_step4")
            )
        ),
        Lesson(
            id = "step_dragon",
            title = "画一条龙",
            description = "身躯、龙头、四肢、翅膀到细节",
            type = LessonType.STEP_BY_STEP,
            difficulty = 5,
            coverAsset = "dragon",
            referenceAsset = "dragon",
            canvasWidth = 1800,
            canvasHeight = 1200,
            steps = listOf(
                LessonStep("身躯", "用 S 形曲线画出龙身", "dragon_step1"),
                LessonStep("龙头", "在前端画头与吻部", "dragon_step2"),
                LessonStep("四肢", "加上腿爪与头角", "dragon_step3"),
                LessonStep("翅膀", "画出展开的翅膀和眼睛", "dragon_step4"),
                LessonStep("细节", "补上尾巴与火焰", "dragon_step5")
            )
        ),

        // —— 神奇数字马戏团 ——
        Lesson(
            id = "color_tadc_cast",
            title = "马戏团合影",
            description = "全员集合涂色页 · 金戈到佐布尔",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "tadc_cast",
            lineArtAsset = "tadc_cast",
            canvasWidth = 1800,
            canvasHeight = 1200
        ),
        Lesson(
            id = "color_tadc_pomni",
            title = "帕姆尼",
            description = "神奇数字马戏团 · 小丑女孩线稿涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "tadc_pomni",
            lineArtAsset = "tadc_pomni",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_jax",
            title = "杰克斯",
            description = "神奇数字马戏团 · 紫色兔子涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "tadc_jax",
            lineArtAsset = "tadc_jax",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_ragatha",
            title = "拉加莎",
            description = "神奇数字马戏团 · 布偶女孩涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "tadc_ragatha",
            lineArtAsset = "tadc_ragatha",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_caine",
            title = "凯恩",
            description = "神奇数字马戏团 · 牙齿主持人涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "tadc_caine",
            lineArtAsset = "tadc_caine",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_kinger",
            title = "金戈",
            description = "神奇数字马戏团 · 棋王造型涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "tadc_kinger",
            lineArtAsset = "tadc_kinger",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_gangle",
            title = "甘戈",
            description = "神奇数字马戏团 · 面具缎带涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "tadc_gangle",
            lineArtAsset = "tadc_gangle",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_zooble",
            title = "佐布尔",
            description = "神奇数字马戏团 · 拼搭玩具涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "tadc_zooble",
            lineArtAsset = "tadc_zooble",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "step_tadc_pomni",
            title = "画帕姆尼",
            description = "头、帽子、五官到身体，分步学画小丑女孩",
            type = LessonType.STEP_BY_STEP,
            difficulty = 3,
            coverAsset = "tadc_pomni",
            referenceAsset = "tadc_pomni",
            canvasWidth = 1400,
            canvasHeight = 1600,
            steps = listOf(
                LessonStep("头型", "先画圆形的脸", "tadc_pomni_step1"),
                LessonStep("帽子", "加上双尖小丑帽和铃铛", "tadc_pomni_step2"),
                LessonStep("五官", "画上大眼睛和微笑", "tadc_pomni_step3"),
                LessonStep("身体", "补上绉领、身体和手脚", "tadc_pomni_step4")
            )
        ),
        Lesson(
            id = "trace_tadc_jax",
            title = "描摹杰克斯",
            description = "临摹高个子兔子轮廓",
            type = LessonType.TRACING,
            difficulty = 3,
            coverAsset = "tadc_jax",
            referenceAsset = "tadc_jax",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_ribbit",
            title = "瑞比特",
            description = "杰克斯的青蛙朋友（后抽象化）",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "tadc_ribbit",
            lineArtAsset = "tadc_ribbit",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_kaufmo",
            title = "卡夫莫",
            description = "试播集中抽象化的黄衣小丑",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "tadc_kaufmo",
            lineArtAsset = "tadc_kaufmo",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_bubble",
            title = "泡泡",
            description = "凯恩身边爱笑的尖牙泡泡助手",
            type = LessonType.COLORING,
            difficulty = 1,
            coverAsset = "tadc_bubble",
            lineArtAsset = "tadc_bubble",
            canvasWidth = 1400,
            canvasHeight = 1400
        ),
        Lesson(
            id = "color_tadc_queenie",
            title = "奎妮",
            description = "金戈的妻子 · 皇后棋造型（后抽象化）",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "tadc_queenie",
            lineArtAsset = "tadc_queenie",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_scratch",
            title = "斯夸奇",
            description = "最早抽象化的成员之一 · 黄狗造型",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "tadc_scratch",
            lineArtAsset = "tadc_scratch",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_gummigoo",
            title = "哥米果",
            description = "糖果谷 · 戴牛仔帽的软糖鳄鱼",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "tadc_gummigoo",
            lineArtAsset = "tadc_gummigoo",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_orbsman",
            title = "球人",
            description = "蓝色圆球拼成的糊糊NPC",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "tadc_orbsman",
            lineArtAsset = "tadc_orbsman",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_abstract",
            title = "抽象化形态",
            description = "精神崩溃后变成的多眼黑色几何体",
            type = LessonType.COLORING,
            difficulty = 4,
            coverAsset = "tadc_abstract",
            lineArtAsset = "tadc_abstract",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_gloink",
            title = "哥林克女王",
            description = "害虫王国的几何虫后",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "tadc_gloink",
            lineArtAsset = "tadc_gloink",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_tadc_loolilalu",
            title = "卢莉拉露公主",
            description = "糖果谷 · 棒棒糖发型公主",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "tadc_loolilalu",
            lineArtAsset = "tadc_loolilalu",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "trace_tadc_ribbit",
            title = "描摹瑞比特",
            description = "临摹青蛙朋友的圆眼与四肢",
            type = LessonType.TRACING,
            difficulty = 2,
            coverAsset = "tadc_ribbit",
            referenceAsset = "tadc_ribbit",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "step_tadc_kaufmo",
            title = "画卡夫莫",
            description = "对照黄衣小丑轮廓临摹练习",
            type = LessonType.TRACING,
            difficulty = 3,
            coverAsset = "tadc_kaufmo",
            referenceAsset = "tadc_kaufmo",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),

        // —— 三角洲行动 · 干员与枪械 ——
        Lesson(
            id = "color_delta_operator",
            title = "三角洲干员",
            description = "战术背心与步枪干员涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "delta_operator",
            lineArtAsset = "delta_operator",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_delta_ar",
            title = "突击步枪",
            description = "三角洲风格步枪侧视线稿",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "delta_ar",
            lineArtAsset = "delta_ar",
            canvasWidth = 1800,
            canvasHeight = 1000
        ),
        Lesson(
            id = "color_delta_sniper",
            title = "狙击步枪",
            description = "带瞄准镜的长枪线稿",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "delta_sniper",
            lineArtAsset = "delta_sniper",
            canvasWidth = 1800,
            canvasHeight = 1000
        ),
        Lesson(
            id = "color_delta_pistol",
            title = "战术手枪",
            description = "手枪侧视涂色练习",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "delta_pistol",
            lineArtAsset = "delta_pistol",
            canvasWidth = 1600,
            canvasHeight = 1200
        ),
        Lesson(
            id = "color_delta_shotgun",
            title = "霰弹枪",
            description = "短管霰弹枪线稿涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "delta_shotgun",
            lineArtAsset = "delta_shotgun",
            canvasWidth = 1800,
            canvasHeight = 1000
        ),
        Lesson(
            id = "color_delta_helmet",
            title = "战术头盔",
            description = "护目镜与挂载点细节涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "delta_helmet",
            lineArtAsset = "delta_helmet",
            canvasWidth = 1400,
            canvasHeight = 1400
        ),
        Lesson(
            id = "step_delta_operator",
            title = "画三角洲干员",
            description = "头盔、背心、持枪到双腿四步完成",
            type = LessonType.STEP_BY_STEP,
            difficulty = 4,
            coverAsset = "delta_operator",
            referenceAsset = "delta_operator",
            canvasWidth = 1400,
            canvasHeight = 1600,
            steps = listOf(
                LessonStep("头盔", "画头部与战术头盔", "delta_operator_step1"),
                LessonStep("背心", "画出躯干与战术背心横线", "delta_operator_step2"),
                LessonStep("持枪", "加上手臂与手持步枪", "delta_operator_step3"),
                LessonStep("双腿", "画上腿部和靴子", "delta_operator_step4")
            )
        ),
        Lesson(
            id = "trace_delta_ar",
            title = "描摹突击步枪",
            description = "临摹枪身、枪托与弹匣轮廓",
            type = LessonType.TRACING,
            difficulty = 3,
            coverAsset = "delta_ar",
            referenceAsset = "delta_ar",
            canvasWidth = 1800,
            canvasHeight = 1000
        ),

        // —— 漫威超级英雄 ——
        Lesson(
            id = "color_mv_spider",
            title = "蜘蛛侠",
            description = "漫威 · 蛛网战士涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "mv_spider",
            lineArtAsset = "mv_spider",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_mv_cap",
            title = "美国队长",
            description = "漫威 · 盾牌英雄涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "mv_cap",
            lineArtAsset = "mv_cap",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_mv_iron",
            title = "钢铁侠头盔",
            description = "漫威 · 面甲特写涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "mv_iron",
            lineArtAsset = "mv_iron",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_mv_thor",
            title = "雷神",
            description = "漫威 · 持锤英雄涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "mv_thor",
            lineArtAsset = "mv_thor",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_mv_hulk",
            title = "绿巨人",
            description = "漫威 · 壮硕身形涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "mv_hulk",
            lineArtAsset = "mv_hulk",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_mv_panther",
            title = "黑豹面具",
            description = "漫威 · 黑豹头盔涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "mv_panther",
            lineArtAsset = "mv_panther",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_mv_shield",
            title = "美队盾牌",
            description = "同心圆与星星图案涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "mv_shield",
            lineArtAsset = "mv_shield",
            canvasWidth = 1400,
            canvasHeight = 1400
        ),
        Lesson(
            id = "step_mv_spider",
            title = "画蜘蛛侠",
            description = "头、战衣、眼罩到蛛丝四步",
            type = LessonType.STEP_BY_STEP,
            difficulty = 4,
            coverAsset = "mv_spider",
            referenceAsset = "mv_spider",
            canvasWidth = 1400,
            canvasHeight = 1600,
            steps = listOf(
                LessonStep("头部", "先画椭圆头型", "mv_spider_step1"),
                LessonStep("战衣", "画身体并加上蜘蛛标志", "mv_spider_step2"),
                LessonStep("眼罩", "画透镜眼与抬起的手臂", "mv_spider_step3"),
                LessonStep("蛛丝", "补上双腿与蛛丝弧线", "mv_spider_step4")
            )
        ),
        Lesson(
            id = "trace_mv_iron",
            title = "描摹钢铁侠盔",
            description = "临摹面甲与眼槽结构",
            type = LessonType.TRACING,
            difficulty = 4,
            coverAsset = "mv_iron",
            referenceAsset = "mv_iron",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),

        // —— 迪士尼人物 ——
        Lesson(
            id = "color_ds_mickey",
            title = "米老鼠",
            description = "迪士尼 · 经典圆耳造型涂色",
            type = LessonType.COLORING,
            difficulty = 1,
            coverAsset = "ds_mickey",
            lineArtAsset = "ds_mickey",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_ds_elsa",
            title = "冰雪女王",
            description = "迪士尼 · 长辫礼服涂色",
            type = LessonType.COLORING,
            difficulty = 3,
            coverAsset = "ds_elsa",
            lineArtAsset = "ds_elsa",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_ds_stitch",
            title = "史迪奇",
            description = "迪士尼 · 大耳朵外星宝宝涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "ds_stitch",
            lineArtAsset = "ds_stitch",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_ds_baymax",
            title = "大白",
            description = "迪士尼 · 充气医护机器人涂色",
            type = LessonType.COLORING,
            difficulty = 1,
            coverAsset = "ds_baymax",
            lineArtAsset = "ds_baymax",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_ds_princess",
            title = "迪士尼公主",
            description = "皇冠与蓬松裙摆涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "ds_princess",
            lineArtAsset = "ds_princess",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_ds_donald",
            title = "唐老鸭",
            description = "迪士尼 · 水手帽与喙涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "ds_donald",
            lineArtAsset = "ds_donald",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_ds_pooh",
            title = "小熊维尼",
            description = "迪士尼 · 圆滚滚小熊涂色",
            type = LessonType.COLORING,
            difficulty = 1,
            coverAsset = "ds_pooh",
            lineArtAsset = "ds_pooh",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "color_ds_olaf",
            title = "雪宝",
            description = "迪士尼 · 三层雪人涂色",
            type = LessonType.COLORING,
            difficulty = 2,
            coverAsset = "ds_olaf",
            lineArtAsset = "ds_olaf",
            canvasWidth = 1400,
            canvasHeight = 1600
        ),
        Lesson(
            id = "step_ds_mickey",
            title = "画米老鼠",
            description = "脸、耳朵、五官到身体四步",
            type = LessonType.STEP_BY_STEP,
            difficulty = 2,
            coverAsset = "ds_mickey",
            referenceAsset = "ds_mickey",
            canvasWidth = 1400,
            canvasHeight = 1600,
            steps = listOf(
                LessonStep("脸圆", "先画中间的大圆脸", "ds_mickey_step1"),
                LessonStep("耳朵", "左右各加一个圆耳朵", "ds_mickey_step2"),
                LessonStep("五官", "画眼睛和鼻子", "ds_mickey_step3"),
                LessonStep("身体", "补上身体、手套和手臂", "ds_mickey_step4")
            )
        ),
        Lesson(
            id = "trace_ds_stitch",
            title = "描摹史迪奇",
            description = "临摹大耳朵与身形轮廓",
            type = LessonType.TRACING,
            difficulty = 3,
            coverAsset = "ds_stitch",
            referenceAsset = "ds_stitch",
            canvasWidth = 1400,
            canvasHeight = 1600
        )
    )

    fun find(id: String): Lesson? = lessons.find { it.id == id }
}
