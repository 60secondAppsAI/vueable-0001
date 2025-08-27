<template> 


    <div>
        <div class="row card-container">
            <div class="col video-card" v-for="video in videos" :key="video.videoId">
                <div class="video-info">
                
                         <div class="video-image">
                            <img :src="require('@/assets/a01.png')" alt="Video image" class="video-img" />
                        </div>

        		<div class="video-name"><a :href="'#video/' +  video.videoId"  target="_blank" class="video-link">{{ video.url }}</a></div>
		  	        		<div class="video-detail">{{ video.description }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        videos: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.video-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.video-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.video-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.video-info {
    margin-top: 0px;
}

.video-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.video-details p {
    margin-top: 0px;
    text-align: left;
}

.video-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.video-image {
	height: 200px;

}

.video-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
